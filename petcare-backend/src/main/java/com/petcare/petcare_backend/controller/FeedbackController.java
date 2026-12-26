package com.petcare.petcare_backend.controller;
// ================================================================
// FILE: src/main/java/com/petcare/controller/FeedbackController.java
// ================================================================
import com.petcare.petcare_backend.model.Feedback;
import com.petcare.petcare_backend.repository.FeedbackRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/feedback")
@CrossOrigin(origins = "*")
public class FeedbackController {

    @Autowired private FeedbackRepository feedbackRepo;

    // POST /api/feedback — Submit a review
    @PostMapping
    public ResponseEntity<Feedback> submit(@RequestBody Feedback f) {
        return ResponseEntity.ok(feedbackRepo.save(f));
    }

    // GET /api/feedback — Get all feedback (Admin)
    @GetMapping
    public List<Feedback> getAll() {
        return feedbackRepo.findByOrderByCreatedAtDesc();
    }
}