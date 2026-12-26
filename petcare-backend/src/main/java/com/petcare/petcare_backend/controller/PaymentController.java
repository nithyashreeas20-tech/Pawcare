package com.petcare.petcare_backend.controller;
// ================================================================
// FILE: src/main/java/com/petcare/controller/PaymentController.java
// ================================================================
import com.petcare.petcare_backend.model.Payment;
import com.petcare.petcare_backend.repository.PaymentRepository;
import com.petcare.petcare_backend.repository.BillRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/payments")
@CrossOrigin(origins = "*")
public class PaymentController {

    @Autowired private PaymentRepository payRepo;
    @Autowired private BillRepository    billRepo;

    // POST /api/payments — Process a payment
    // Also marks the related bill as Paid
    @PostMapping
    public ResponseEntity<Payment> processPayment(@RequestBody Payment payment) {
        // Save the payment record
        Payment saved = payRepo.save(payment);

        // Mark the bill as Paid (if billId was provided)
        if (payment.getBillId() != null) {
            billRepo.findById(payment.getBillId()).ifPresent(bill -> {
                bill.setStatus("Paid");
                billRepo.save(bill);
            });
        }

        return ResponseEntity.ok(saved);
    }

    // GET /api/payments/user/5 — Get payment history for a user
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Payment>> getByUser(@PathVariable Long userId) {
        return ResponseEntity.ok(payRepo.findByUserIdOrderByPaymentDateDesc(userId));
    }
}