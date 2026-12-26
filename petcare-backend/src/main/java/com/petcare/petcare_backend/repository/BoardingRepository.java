package com.petcare.petcare_backend.repository;
// ================================================================
// FILE: src/main/java/com/petcare/repository/BoardingRepository.java
// ================================================================

import com.petcare.petcare_backend.model.Boarding;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BoardingRepository extends JpaRepository<Boarding, Long> {
    List<Boarding> findByUserIdOrderByCheckInDateDesc(Long userId);
    // Find all currently occupied room numbers (for the room map)
    List<Boarding> findByStatusIn(List<String> statuses);
}

