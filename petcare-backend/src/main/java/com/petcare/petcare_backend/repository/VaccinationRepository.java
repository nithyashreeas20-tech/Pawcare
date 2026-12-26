package com.petcare.petcare_backend.repository;
// ================================================================
// FILE: src/main/java/com/petcare/repository/VaccinationRepository.java
// ================================================================
import com.petcare.petcare_backend.model.Vaccination;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface VaccinationRepository extends JpaRepository<Vaccination, Long> {
    // Get all vaccinations for a pet, newest first
    List<Vaccination> findByPetIdOrderByDateGivenDesc(Long petId);
}
