package com.petcare.petcare_backend.repository;
// ================================================================
// FILE: src/main/java/com/petcare/repository/PrescriptionRepository.java
// ================================================================
import com.petcare.petcare_backend.model.Prescription;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PrescriptionRepository extends JpaRepository<Prescription, Long> {

    // Get all prescriptions for a specific pet
    // List<Prescription> findByidPrescriptions(Long id);
    List<Prescription> findByPetId(Long petId);
}
