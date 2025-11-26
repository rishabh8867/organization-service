package com.example.organizers.service;

import com.example.organizers.dto.OrganizerCreateRequest;
import com.example.organizers.dto.OrganizerDetailResponse;
import com.example.organizers.dto.OrganizerLightResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@SuppressWarnings("unused")
public interface OrganizerService {
    OrganizerDetailResponse create(OrganizerCreateRequest request);
    OrganizerDetailResponse getById(Long id);
    Page<OrganizerLightResponse> search(String q, Pageable pageable);
    void softDelete(Long id);
}

