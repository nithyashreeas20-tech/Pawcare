package com.petcare.petcare_backend.controller;
// ================================================================
// FILE: src/main/java/com/petcare/controller/AppointmentController.java
// ================================================================
import com.petcare.petcare_backend.model.Appointment;
import com.petcare.petcare_backend.model.Bill;
import com.petcare.petcare_backend.repository.AppointmentRepository;
import com.petcare.petcare_backend.repository.BillRepository;
import com.petcare.petcare_backend.repository.PetRepository;
import com.petcare.petcare_backend.repository.VetRepository;
import com.petcare.petcare_backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/appointments")
@CrossOrigin(origins = "*")
public class AppointmentController {

    @Autowired private AppointmentRepository apptRepo;
    @Autowired private PetRepository         petRepo;
    @Autowired private VetRepository         vetRepo;
    @Autowired private UserRepository        userRepo;
    @Autowired private BillRepository        billRepo;

    // ── BOOK APPOINTMENT ──
    // POST /api/appointments
    // Called: book-appointment.html form submit
    @PostMapping
    public ResponseEntity<Appointment> bookAppointment(@RequestBody Appointment appt) {
        appt.setStatus("Pending"); // always starts as Pending
        return ResponseEntity.ok(apptRepo.save(appt));
    }

    // ── GET USER'S APPOINTMENTS ──
    // GET /api/appointments/user/5
    // Returns appointments with pet name + vet name attached
    // (The HTML needs these names to display in the table)
    // GET /api/appointments
    // Admin view: returns every appointment request with names attached
    @GetMapping
    public ResponseEntity<List<Map<String, Object>>> getAllAppointments() {
        List<Appointment> appts = apptRepo.findAll();
        List<Map<String, Object>> result = new ArrayList<>();

        for (Appointment a : appts) {
            Map<String, Object> row = new LinkedHashMap<>();
            row.put("id",              a.getId());
            row.put("userId",          a.getUserId());
            row.put("petId",           a.getPetId());
            row.put("vetId",           a.getVetId());
            row.put("appointmentDate", a.getAppointmentDate());
            row.put("appointmentTime", a.getAppointmentTime());
            row.put("reason",          a.getReason());
            row.put("notes",           a.getNotes());
            row.put("status",          a.getStatus());

            petRepo.findById(a.getPetId()).ifPresent(p -> row.put("petName", p.getName()));
            vetRepo.findById(a.getVetId()).ifPresent(v -> row.put("vetName", v.getName()));
            userRepo.findById(a.getUserId()).ifPresent(u -> {
                row.put("ownerName", u.getName());
                row.put("ownerPhone", u.getPhone());
            });

            result.add(row);
        }
        return ResponseEntity.ok(result);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Map<String, Object>>> getUserAppointments(@PathVariable Long userId) {
        List<Appointment> appts = apptRepo.findByUserId(userId);
        List<Map<String, Object>> result = new ArrayList<>();

        for (Appointment a : appts) {
            Map<String, Object> row = new LinkedHashMap<>();
            row.put("id",              a.getId());
            row.put("userId",          a.getUserId());
            row.put("petId",           a.getPetId());
            row.put("appointmentDate", a.getAppointmentDate());
            row.put("appointmentTime", a.getAppointmentTime());
            row.put("reason",          a.getReason());
            row.put("status",          a.getStatus());

            // Look up the pet's name and add it to the response
            // This way the frontend gets petName directly — no extra API call needed
            petRepo.findById(a.getPetId()).ifPresent(p -> row.put("petName", p.getName()));
            vetRepo.findById(a.getVetId()).ifPresent(v -> row.put("vetName", v.getName()));

            result.add(row);
        }
        return ResponseEntity.ok(result);
    }

    // ── UPDATE STATUS ──
    // PUT /api/appointments/5/status
    // Body: { "status": "Confirmed" }
    // Called: When vet or admin confirms/cancels appointment
    @PutMapping("/{id}/status")
    public ResponseEntity<String> updateStatus(@PathVariable Long id, @RequestBody Map<String, String> body) {
        return apptRepo.findById(id).map(a -> {
            a.setStatus(body.get("status")); // update status
            apptRepo.save(a);
            if ("Confirmed".equals(body.get("status"))) {
                createPendingAppointmentBill(a);
            }
            return ResponseEntity.ok("Status updated to: " + body.get("status"));
        }).orElse(ResponseEntity.notFound().build());
    }

    private void createPendingAppointmentBill(Appointment a) {
        boolean exists = billRepo.findAll().stream()
            .anyMatch(b -> a.getId().equals(b.getAppointmentId()) && !"Paid".equals(b.getStatus()));
        if (exists) return;

        Bill bill = new Bill();
        bill.setUserId(a.getUserId());
        bill.setPetId(a.getPetId());
        bill.setAppointmentId(a.getId());
        bill.setServiceType("Vet Appointment");
        bill.setAmount(300.0);
        bill.setStatus("Pending");
        billRepo.save(bill);
    }
}
