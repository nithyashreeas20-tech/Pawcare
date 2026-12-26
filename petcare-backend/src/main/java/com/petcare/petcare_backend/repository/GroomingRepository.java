package com.petcare.petcare_backend.repository;
// ================================================================
// FILE: src/main/java/com/petcare/repository/GroomingRepository.java
// ================================================================
import com.petcare.petcare_backend.model.Grooming;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface GroomingRepository extends JpaRepository<Grooming, Long> {
    List<Grooming> findByUserIdOrderByAppointmentDateDesc(Long userId);
}
