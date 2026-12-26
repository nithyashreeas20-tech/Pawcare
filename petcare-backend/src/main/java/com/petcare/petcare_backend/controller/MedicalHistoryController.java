package com.petcare.petcare_backend.controller;
// ================================================================
// FILE: src/main/java/com/petcare/controller/MedicalHistoryController.java
// ================================================================
import com.petcare.petcare_backend.model.MedicalHistory;
import com.petcare.petcare_backend.repository.MedicalHistoryRepository;
import com.petcare.petcare_backend.repository.VetRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/medical-history")
@CrossOrigin(origins = "*")
public class MedicalHistoryController {

    @Autowired private MedicalHistoryRepository medRepo;
    @Autowired private VetRepository            vetRepo;

    // ── SAVE RECORD ──
    // POST /api/medical-history
    // Called: medical-history.html form submit
    @PostMapping
    public ResponseEntity<MedicalHistory> saveRecord(@RequestBody MedicalHistory record) {
        return ResponseEntity.ok(medRepo.save(record));
    }

    // ── GET PET'S HISTORY ──
    // GET /api/medical-history/pet/3
    // Returns records with vet name attached
    @GetMapping("/pet/{petId}")
    public ResponseEntity<List<Map<String, Object>>> getPetHistory(@PathVariable Long petId) {
        List<MedicalHistory> records = medRepo.findByPetIdOrderByVisitDateDesc(petId);
        List<Map<String, Object>> result = new ArrayList<>();

        for (MedicalHistory r : records) {
            Map<String, Object> row = new LinkedHashMap<>();
            row.put("id",            r.getId());
            row.put("visitDate",     r.getVisitDate());
            row.put("diagnosis",     r.getDiagnosis());
            row.put("treatment",     r.getTreatment());
            row.put("notes",         r.getNotes());
            // Attach vet name so frontend can display "Dr. Priya" directly
            if (r.getVetId() != null) {
                vetRepo.findById(r.getVetId()).ifPresent(v -> row.put("vetName", v.getName()));
            }
            result.add(row);
        }
        return ResponseEntity.ok(result);
    }
}