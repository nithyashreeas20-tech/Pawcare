package com.petcare.petcare_backend.repository;
// ================================================================
// FILE: src/main/java/com/petcare/repository/AdoptablePetRepository.java
// ================================================================
import com.petcare.petcare_backend.model.AdoptablePet;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AdoptablePetRepository extends JpaRepository<AdoptablePet, Long> {
}