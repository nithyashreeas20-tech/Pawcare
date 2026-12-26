package com.petcare.petcare_backend.repository;
// ================================================================
// FILE: src/main/java/com/petcare/repository/PaymentRepository.java
// ================================================================

import com.petcare.petcare_backend.model.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
    // Get all payments by a user, newest first
    List<Payment> findByUserIdOrderByPaymentDateDesc(Long userId);
}
