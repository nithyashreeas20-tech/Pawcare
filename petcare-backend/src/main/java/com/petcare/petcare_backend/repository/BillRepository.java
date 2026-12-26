package com.petcare.petcare_backend.repository;
// ================================================================
// FILE: src/main/java/com/petcare/repository/BillRepository.java
// ================================================================
import com.petcare.petcare_backend.model.Bill;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BillRepository extends JpaRepository<Bill, Long> {
    // Get all bills for a user, newest first
    List<Bill> findByUserIdOrderByCreatedAtDesc(Long userId);
}
