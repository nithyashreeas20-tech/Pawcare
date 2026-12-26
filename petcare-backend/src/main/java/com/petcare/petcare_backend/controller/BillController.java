package com.petcare.petcare_backend.controller;

// ================================================================
// FILE: src/main/java/com/petcare/controller/BillController.java
// ================================================================
import com.petcare.petcare_backend.model.Bill;
import com.petcare.petcare_backend.repository.BillRepository;
import com.petcare.petcare_backend.repository.PetRepository;
import com.petcare.petcare_backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/bills")
@CrossOrigin(origins = "*")
public class BillController {

    @Autowired
    private BillRepository billRepo;
    @Autowired
    private PetRepository petRepo;
    @Autowired
    private UserRepository userRepo;

    // POST /api/bills — Create a new bill
    // Typically called automatically when a service is booked
    @PostMapping
    public ResponseEntity<Bill> create(@RequestBody Bill bill) {
        return ResponseEntity.ok(billRepo.save(bill));
    }

    // GET /api/bills/user/5 — All bills for a user with pet name attached
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Map<String, Object>>> getByUser(@PathVariable Long userId) {
        return ResponseEntity.ok(buildBillResponse(billRepo.findByUserIdOrderByCreatedAtDesc(userId)));
    }

    // GET /api/bills — Admin dashboard view of all user bills
    @GetMapping
    public ResponseEntity<List<Map<String, Object>>> getAll() {
        return ResponseEntity.ok(buildBillResponse(billRepo.findAll()));
    }

    private List<Map<String, Object>> buildBillResponse(List<Bill> bills) {
        List<Map<String, Object>> result = new ArrayList<>();
        for (Bill b : bills) {
            Map<String, Object> row = new LinkedHashMap<>();
            row.put("id", b.getId());
            row.put("userId", b.getUserId());
            row.put("petId", b.getPetId());
            row.put("serviceType", b.getServiceType());
            row.put("amount", b.getAmount());
            row.put("status", b.getStatus());
            row.put("createdAt", b.getCreatedAt());
            row.put("boardingId", b.getBoardingId());
            row.put("appointmentId", b.getAppointmentId());
            row.put("groomingId", b.getGroomingId());
            row.put("adoptionId", b.getAdoptionId());
            if (b.getPetId() != null)
                petRepo.findById(b.getPetId()).ifPresent(p -> row.put("petName", p.getName()));
            if (b.getUserId() != null)
                userRepo.findById(b.getUserId()).ifPresent(u -> row.put("userName", u.getName()));
            result.add(row);
        }
        return result;
    }

    // PUT /api/bills/5/pay — Mark a bill as Paid
    // Called when payment is successfully processed
    @PutMapping("/{id}/pay")
    public ResponseEntity<String> markPaid(@PathVariable Long id) {
        return billRepo.findById(id).map(b -> {
            b.setStatus("Paid");
            billRepo.save(b);
            return ResponseEntity.ok("Bill marked as paid");
        }).orElse(ResponseEntity.notFound().build());
    }

    // ADD TO BillController.java — Count pending bills (for admin stats)
    @GetMapping("/pending/count")
    public ResponseEntity<Map<String, Long>> pendingCount() {
        long count = billRepo.findAll().stream().filter(b -> "Pending".equals(b.getStatus())).count();
        return ResponseEntity.ok(Map.of("count", count));
    }
}
