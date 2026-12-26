package com.petcare.petcare_backend.repository;
// ================================================================
// FILE: src/main/java/com/petcare/repository/VetRepository.java
// ================================================================
import com.petcare.petcare_backend.model.Vet;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VetRepository extends JpaRepository<Vet, Long> {
    // JpaRepository gives us: findAll(), findById(), save(), deleteById()
    // No custom methods needed for now
}
