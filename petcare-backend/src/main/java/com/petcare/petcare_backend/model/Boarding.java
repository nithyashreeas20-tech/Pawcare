package com.petcare.petcare_backend.model;
// ================================================================
// FILE: src/main/java/com/petcare/model/Boarding.java
// ================================================================
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "boarding")
@Data @NoArgsConstructor @AllArgsConstructor
public class Boarding {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "pet_id")
    private Long petId;

    @Column(name = "user_id")
    private Long userId;

    private LocalDate checkInDate;
    private LocalDate checkOutDate;
    private String roomType;       // Standard Kennel, Deluxe Suite, VIP Cottage, Cat Condo
    private String roomNumber;     // e.g. "S-3" (assigned by admin)
    private Double amount;
    private String feedingInstructions;
    private String medicalNeeds;
    private String emergencyContact;
    private String status = "Pending";  // Pending → Approved → Checked-In → Checked-Out
}