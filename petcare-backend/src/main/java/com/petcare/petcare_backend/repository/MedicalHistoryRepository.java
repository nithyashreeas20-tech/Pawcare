package com.petcare.petcare_backend.repository;
// ================================================================
// FILE: src/main/java/com/petcare/repository/MedicalHistoryRepository.java
// ================================================================
import com.petcare.petcare_backend.model.MedicalHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MedicalHistoryRepository extends JpaRepository<MedicalHistory, Long> {

    // Get all records for one pet, ordered by most recent first
    List<MedicalHistory> findByPetIdOrderByVisitDateDesc(Long petId);
}
