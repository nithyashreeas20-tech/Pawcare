package com.petcare.petcare_backend.repository;
// ================================================================
// FILE: src/main/java/com/petcare/repository/PetRepository.java
// ================================================================
import com.petcare.petcare_backend.model.Pet;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PetRepository extends JpaRepository<Pet, Long> {

    // Finds all pets belonging to a specific user
    // SQL: SELECT * FROM pets WHERE user_id = ?
    List<Pet> findByUserId(Long userId);
}