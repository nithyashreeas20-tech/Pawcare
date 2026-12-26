package com.petcare.petcare_backend.repository;
// ================================================================
// FILE: src/main/java/com/petcare/repository/FeedbackRepository.java
// ================================================================

import com.petcare.petcare_backend.model.Feedback;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface FeedbackRepository extends JpaRepository<Feedback, Long> {
    List<Feedback> findByOrderByCreatedAtDesc();
}

