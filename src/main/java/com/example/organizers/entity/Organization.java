package com.example.organizers.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;

@SuppressWarnings("unused")
@Entity
@Table(
        name = "organizations",
        indexes = {
                @Index(columnList = "name"),
                @Index(columnList = "email"),
                @Index(columnList = "phone")
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Organization {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String organizerCode;  // ORG00001

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false, unique = true)
    private String phone;

    private String businessType;

    @Enumerated(EnumType.STRING)
    private Status status = Status.ACTIVE;

    private Instant createdAt;
    private Instant updatedAt;

    private boolean deleted = false; // Soft delete flag

    public enum Status { ACTIVE, INACTIVE }

    @PrePersist
    public void prePersist() {
        createdAt = Instant.now();
        updatedAt = createdAt;
    }

    @PreUpdate
    public void preUpdate() {
        updatedAt = Instant.now();
    }
}


