package com.example.organizers.controller;

import com.example.organizers.dto.OrganizerCreateRequest;
import com.example.organizers.dto.OrganizerDetailResponse;
import com.example.organizers.service.OrganizerService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.Instant;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SuppressWarnings("unused")
@WebMvcTest(controllers = OrganizerController.class)
@Import(OrganizerControllerTest.Config.class)
class OrganizerControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private OrganizerService service;

    @Autowired
    private ObjectMapper objectMapper;

    @TestConfiguration
    static class Config {
        @Bean
        OrganizerService organizerService() {
            return Mockito.mock(OrganizerService.class);
        }
    }

    @Test
    void create_returns201() throws Exception {

        OrganizerCreateRequest req = new OrganizerCreateRequest();
        req.setName("Acme");
        req.setEmail("a@acme.com");
        req.setPhone("9876543210");

        OrganizerDetailResponse resp = new OrganizerDetailResponse(
                1L, "ORG00001", "Acme", "a@acme.com",
                "9876543210", "Events", "ACTIVE",
                Instant.now(), Instant.now()
        );

        when(service.create(any())).thenReturn(resp);

        mockMvc.perform(post("/api/organizers")
                        .contentType("application/json")
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.organizerCode").value("ORG00001"));
    }
}


