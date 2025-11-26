package com.example.organizers.dto;

import lombok.*;

@SuppressWarnings("unused")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrganizerLightResponse {

    private Long id;
    private String organizerCode;
    private String name;
    private String email;
    private String phone;
}
