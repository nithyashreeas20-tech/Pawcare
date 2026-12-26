package com.petcare.petcare_backend.model;
// ================================================================
// FILE: src/main/java/com/petcare/model/Vet.java
// ================================================================
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "vets")
@Data @NoArgsConstructor @AllArgsConstructor
public class Vet {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    private String specialization;  // e.g. "Small Animals", "Surgery"
    private String phone;
    private String email;
    private String availableDays;   // e.g. "Mon,Tue,Wed,Thu,Fri"
}