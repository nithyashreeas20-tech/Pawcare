package com.petcare.petcare_backend.controller;
// ================================================================
// FILE: src/main/java/com/petcare/controller/GroomingController.java
// ================================================================;
import com.petcare.petcare_backend.model.Grooming;
import com.petcare.petcare_backend.model.Bill;
import com.petcare.petcare_backend.repository.GroomingRepository;
import com.petcare.petcare_backend.repository.BillRepository;
import com.petcare.petcare_backend.repository.PetRepository;
import com.petcare.petcare_backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/grooming")
@CrossOrigin(origins = "*")
public class GroomingController {

    @Autowired private GroomingRepository groomRepo;
    @Autowired private PetRepository      petRepo;
    @Autowired private UserRepository     userRepo;
    @Autowired private BillRepository     billRepo;

    // POST /api/grooming — Book grooming session
    @PostMapping
    public ResponseEntity<Grooming> book(@RequestBody Grooming g) {
        g.setStatus("Pending");
        return ResponseEntity.ok(groomRepo.save(g));
    }

    // GET /api/grooming/user/5 — Get user's grooming history with pet name
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Map<String, Object>>> getByUser(@PathVariable Long userId) {
        List<Grooming> list = groomRepo.findByUserIdOrderByAppointmentDateDesc(userId);
        return ResponseEntity.ok(buildGroomingResponse(list));
    }

    // GET /api/grooming/all — Admin views all grooming requests
    @GetMapping("/all")
    public ResponseEntity<List<Map<String, Object>>> getAll() {
        return ResponseEntity.ok(buildGroomingResponse(groomRepo.findAll()));
    }

    // PUT /api/grooming/5/status — Admin approves or rejects grooming request
    @PutMapping("/{id}/status")
    public ResponseEntity<String> updateStatus(@PathVariable Long id, @RequestBody Map<String, String> body) {
        return groomRepo.findById(id).map(g -> {
            g.setStatus(body.get("status"));
            groomRepo.save(g);
            if ("Approved".equals(body.get("status"))) {
                createPendingGroomingBill(g);
            }
            return ResponseEntity.ok("Grooming request updated to: " + body.get("status"));
        }).orElse(ResponseEntity.notFound().build());
    }

    private void createPendingGroomingBill(Grooming g) {
        boolean exists = billRepo.findAll().stream()
            .anyMatch(b -> g.getId().equals(b.getGroomingId()) && !"Paid".equals(b.getStatus()));
        if (exists) return;

        Bill bill = new Bill();
        bill.setUserId(g.getUserId());
        bill.setPetId(g.getPetId());
        bill.setGroomingId(g.getId());
        bill.setServiceType("Grooming");
        bill.setAmount(g.getAmount());
        bill.setStatus("Pending");
        billRepo.save(bill);
    }

    private List<Map<String, Object>> buildGroomingResponse(List<Grooming> list) {
        List<Map<String, Object>> result = new ArrayList<>();
        for (Grooming g : list) {
            Map<String, Object> row = new LinkedHashMap<>();
            row.put("id",              g.getId());
            row.put("userId",          g.getUserId());
            row.put("petId",           g.getPetId());
            row.put("serviceType",     g.getServiceType());
            row.put("appointmentDate", g.getAppointmentDate());
            row.put("appointmentTime", g.getAppointmentTime());
            row.put("notes",           g.getNotes());
            row.put("amount",          g.getAmount());
            row.put("status",          g.getStatus());
            if (g.getPetId() != null)
                petRepo.findById(g.getPetId()).ifPresent(p -> row.put("petName", p.getName()));
            if (g.getUserId() != null)
                userRepo.findById(g.getUserId()).ifPresent(u -> {
                    row.put("ownerName", u.getName());
                    row.put("ownerPhone", u.getPhone());
                });
            result.add(row);
        }
        return result;
    }
}
