package com.frontdesk.aisupervisor.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class HelpRequest {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String question;

    @Column(length = 1000)
    private String answer;

    private String status; // PENDING, RESOLVED, UNRESOLVED

    private LocalDateTime createdAt;
    private LocalDateTime resolvedAt;
}
