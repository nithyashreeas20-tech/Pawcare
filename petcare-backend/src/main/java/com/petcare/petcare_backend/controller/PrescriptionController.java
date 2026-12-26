package com.petcare.petcare_backend.controller;
// ================================================================
// FILE: src/main/java/com/petcare/controller/PrescriptionController.java
// ================================================================
import com.petcare.petcare_backend.model.Prescription;
import com.petcare.petcare_backend.model.Bill;
import com.petcare.petcare_backend.repository.PrescriptionRepository;
import com.petcare.petcare_backend.repository.PetRepository;
import com.petcare.petcare_backend.repository.VetRepository;
import com.petcare.petcare_backend.repository.BillRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/api/prescriptions")
@CrossOrigin(origins = "*")
public class PrescriptionController {

    @Autowired private PrescriptionRepository rxRepo;
    @Autowired private PetRepository          petRepo;
    @Autowired private VetRepository          vetRepo;
    @Autowired private BillRepository         billRepo;

    // ── SAVE PRESCRIPTION ──
    // POST /api/prescriptions
    // Spring automatically saves the medicines list too (due to @OneToMany + CascadeType.ALL)
    // After saving prescription, automatically generate a bill
    @PostMapping
    public ResponseEntity<?> savePrescription(@RequestBody Prescription rx) {
        try {
            // Save the prescription
            Prescription savedRx = rxRepo.save(rx);
            System.out.println("✅ Prescription saved with ID: " + savedRx.getId());
            
            // Auto-generate a bill for this prescription
            try {
                if (savedRx.getPetId() != null) {
                    var petOpt = petRepo.findById(savedRx.getPetId());
                    if (petOpt.isPresent()) {
                        var pet = petOpt.get();
                        Bill bill = new Bill();
                        bill.setUserId(pet.getUserId());           // Get user from pet
                        bill.setPetId(savedRx.getPetId());
                        bill.setServiceType("Prescription");       // Mark as prescription service
                        bill.setAmount(300.0);                     // Fixed consultation fee
                        bill.setStatus("Pending");
                        Bill savedBill = billRepo.save(bill);      // Save bill to database
                        System.out.println("✅ Bill generated with ID: " + savedBill.getId());
                    } else {
                        System.out.println("❌ Pet not found for ID: " + savedRx.getPetId());
                    }
                } else {
                    System.out.println("❌ PetId is null in prescription");
                }
            } catch (Exception billError) {
                System.err.println("❌ Error generating bill: " + billError.getMessage());
                billError.printStackTrace();
            }
            
            return ResponseEntity.ok(new java.util.HashMap<String, Object>() {{
                put("success", true);
                put("message", "Prescription saved successfully! Bill generated.");
                put("id", savedRx.getId());
                put("prescriptionId", savedRx.getId());
            }});
        } catch (Exception e) {
            System.err.println("❌ Error saving prescription: " + e.getMessage());
            e.printStackTrace();
            return ResponseEntity.badRequest().body(new java.util.HashMap<String, Object>() {{
                put("success", false);
                put("message", "Error saving prescription: " + e.getMessage());
            }});
        }
    }

    @GetMapping
    public ResponseEntity<List<Prescription>> getAllPrescriptions() {
        return ResponseEntity.ok(rxRepo.findAll());
    }

    public String getMethodName(@RequestParam String param) {
        return new String();
    }
    
    // ── GET USER'S PRESCRIPTIONS ──
    // GET /api/prescriptions/user/5
    // Finds all pets for user → finds all prescriptions for those pets
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Map<String, Object>>> getUserPrescriptions(@PathVariable Long userId) {
        // Step 1: Get all pets belonging to this user
        List<com.petcare.petcare_backend.model.Pet> userPets = petRepo.findByUserId(userId);

        List<Map<String, Object>> result = new ArrayList<>();

        // Step 2: For each pet, get all their prescriptions
        for (com.petcare.petcare_backend.model.Pet pet : userPets) {
            List<Prescription> rxs = rxRepo.findByPetId(pet.getId());
            for (Prescription rx : rxs) {
                Map<String, Object> row = new LinkedHashMap<>();
                row.put("id",             rx.getId());
                row.put("appointmentId",  rx.getAppointmentId());
                row.put("petId",          rx.getPetId());
                row.put("vetId",          rx.getVetId());
                row.put("prescribedDate", rx.getPrescribedDate());
                row.put("petName",        pet.getName());
                row.put("instructions",   rx.getInstructions());
                row.put("dietAdvice",     rx.getDietAdvice());
                row.put("medicines",      rx.getMedicines());
                // Build a summary string of medicine names for display
                // e.g. "Amoxicillin, Vitamin C"
                if (rx.getMedicines() != null && !rx.getMedicines().isEmpty()) {
                    String summary = rx.getMedicines().stream()
                        .map(m -> m.getMedicineName())
                        .reduce((a, b) -> a + ", " + b)
                        .orElse("Medicines");
                    row.put("medicineSummary", summary);
                }
                if (rx.getVetId() != null) {
                    vetRepo.findById(rx.getVetId()).ifPresent(v -> row.put("vetName", v.getName()));
                }
                result.add(row);
            }
        }
        return ResponseEntity.ok(result);
    }
}
