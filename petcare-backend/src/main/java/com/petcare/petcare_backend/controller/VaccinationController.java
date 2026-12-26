package com.petcare.petcare_backend.controller;
// ================================================================
// FILE: src/main/java/com/petcare/controller/VaccinationController.java
// ================================================================
import com.petcare.petcare_backend.model.Vaccination;
import com.petcare.petcare_backend.repository.VaccinationRepository;
import com.petcare.petcare_backend.repository.VetRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/vaccinations")
@CrossOrigin(origins = "*")
public class VaccinationController {

    @Autowired private VaccinationRepository vaccRepo;
    @Autowired private VetRepository         vetRepo;

    // POST /api/vaccinations — Save new vaccination record
    @PostMapping
    public ResponseEntity<Vaccination> save(@RequestBody Vaccination v) {
        return ResponseEntity.ok(vaccRepo.save(v));
    }

    // GET /api/vaccinations/pet/3 — All vaccines for one pet, with vet name
    @GetMapping("/pet/{petId}")
    public ResponseEntity<List<Map<String, Object>>> getByPet(@PathVariable Long petId) {
        List<Vaccination> list = vaccRepo.findByPetIdOrderByDateGivenDesc(petId);
        List<Map<String, Object>> result = new ArrayList<>();
        for (Vaccination v : list) {
            Map<String, Object> row = new LinkedHashMap<>();
            row.put("id",           v.getId());
            row.put("vaccineName",  v.getVaccineName());
            row.put("dateGiven",    v.getDateGiven());
            row.put("nextDueDate",  v.getNextDueDate());
            row.put("batchNumber",  v.getBatchNumber());
            row.put("notes",        v.getNotes());
            // Attach vet name for display
            if (v.getVetId() != null)
                vetRepo.findById(v.getVetId()).ifPresent(vet -> row.put("vetName", vet.getName()));
            result.add(row);
        }
        return ResponseEntity.ok(result);
    }
}