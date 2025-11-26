package com.example.organizers.controller;

import com.example.organizers.dto.OrganizerCreateRequest;
import com.example.organizers.dto.OrganizerDetailResponse;
import com.example.organizers.dto.OrganizerLightResponse;
import com.example.organizers.service.OrganizerService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

@SuppressWarnings("unused")
@RestController
@RequestMapping("/api/organizers")
public class OrganizerController {

    private final OrganizerService service;

    public OrganizerController(OrganizerService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<OrganizerDetailResponse> create(@Valid @RequestBody OrganizerCreateRequest request,
                                                          UriComponentsBuilder uriBuilder) {
        OrganizerDetailResponse created = service.create(request);
        return ResponseEntity
                .created(uriBuilder.path("/api/organizers/{id}").buildAndExpand(created.getId()).toUri())
                .body(created);
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrganizerDetailResponse> getById(@PathVariable Long id) {
        OrganizerDetailResponse resp = service.getById(id);
        return ResponseEntity.ok(resp);
    }

    @GetMapping("/search")
    public ResponseEntity<Page<OrganizerLightResponse>> search(
            @RequestParam(required = false, defaultValue = "") String q,
            Pageable pageable) {
        Page<OrganizerLightResponse> page = service.search(q, pageable);
        return ResponseEntity.ok(page);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> softDelete(@PathVariable Long id) {
        service.softDelete(id);
        return ResponseEntity.noContent().build();
    }
}
