package com.example.organizers.service;

import com.example.organizers.dto.OrganizerCreateRequest;
import com.example.organizers.dto.OrganizerDetailResponse;
import com.example.organizers.dto.OrganizerLightResponse;
import com.example.organizers.entity.Organization;
import com.example.organizers.exception.ConflictException;
import com.example.organizers.exception.NotFoundException;
import com.example.organizers.repository.OrganizationRepository;
import com.example.organizers.util.CodeUtil;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;

@SuppressWarnings("unused")
@Service
public class OrganizerServiceImpl implements OrganizerService {

    private final OrganizationRepository repo;

    public OrganizerServiceImpl(OrganizationRepository repo) {
        this.repo = repo;
    }

    @Override
    @Transactional
    public OrganizerDetailResponse create(OrganizerCreateRequest request) {

        // Pre checks (soft delete aware)
        if (repo.existsByEmailAndDeletedFalse(request.getEmail())) {
            throw new ConflictException("Email already exists");
        }
        if (repo.existsByPhoneAndDeletedFalse(request.getPhone())) {
            throw new ConflictException("Phone already exists");
        }

        try {
            // Create entity
            Organization org = new Organization();
            org.setName(request.getName());
            org.setEmail(request.getEmail());
            org.setPhone(request.getPhone());
            org.setBusinessType(request.getBusinessType());
            org.setStatus(Organization.Status.ACTIVE);
            org.setCreatedAt(Instant.now());
            org.setUpdatedAt(Instant.now());
            org.setDeleted(false);

            // First save — generate ID
            org = repo.save(org);

            // Generate organizerCode using ID
            String organizerCode = CodeUtil.formatOrganizerCode(org.getId());
            org.setOrganizerCode(organizerCode);

            // Save final record
            org = repo.save(org);

            return mapToDetail(org);

        } catch (DataIntegrityViolationException ex) {
            throw new ConflictException("Unique constraint violated: " + ex.getMostSpecificCause().getMessage());
        }
    }

    @Override
    @Transactional(readOnly = true)
    public OrganizerDetailResponse getById(Long id) {
        Organization org = repo.findById(id)
                .filter(o -> !o.isDeleted())
                .orElseThrow(() -> new NotFoundException("Organizer not found with id: " + id));
        return mapToDetail(org);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<OrganizerLightResponse> search(String q, Pageable pageable) {
        String safeQuery = (q == null || q.isBlank()) ? "" : q.trim();

        Page<Organization> page = repo.search(safeQuery, pageable);

        return page.map(o -> new OrganizerLightResponse(
                o.getId(), o.getOrganizerCode(), o.getName(), o.getEmail(), o.getPhone()
        ));
    }

    @Override
    @Transactional
    public void softDelete(Long id) {
        Organization org = repo.findById(id)
                .orElseThrow(() -> new NotFoundException("Organizer not found with id: " + id));

        org.setDeleted(true);
        org.setUpdatedAt(Instant.now());

        repo.save(org);
    }

    private OrganizerDetailResponse mapToDetail(Organization o) {
        return new OrganizerDetailResponse(
                o.getId(),
                o.getOrganizerCode(),
                o.getName(),
                o.getEmail(),
                o.getPhone(),
                o.getBusinessType(),
                o.getStatus().name(),
                o.getCreatedAt(),
                o.getUpdatedAt()
        );
    }
}
