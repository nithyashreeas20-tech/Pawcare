package com.petcare.petcare_backend.model;
// ================================================================
// FILE: src/main/java/com/petcare/model/Feedback.java
// ================================================================

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "feedback")
@Data @NoArgsConstructor @AllArgsConstructor
public class Feedback {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id")
    private Long userId;

    @Column(name = "vet_id")
    private Long vetId;

    private String serviceType;  // Vet Appointment, Grooming, etc.
    private Integer rating;      // 1 - 5

    @Column(length = 1000)
    private String reviewText;

    @Column(columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    private LocalDateTime createdAt = LocalDateTime.now();
}