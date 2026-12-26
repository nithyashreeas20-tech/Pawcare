package com.petcare.petcare_backend.controller;
// ================================================================
// FILE: src/main/java/com/petcare/controller/AdoptablePetController.java
// ================================================================
import com.petcare.petcare_backend.model.AdoptablePet;
import com.petcare.petcare_backend.repository.AdoptablePetRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/adoptable-pets")
@CrossOrigin(origins = "*")
public class AdoptablePetController {

    @Autowired
    private AdoptablePetRepository adoptablePetRepo;

    // GET /api/adoptable-pets — Get all available pets for adoption
    @GetMapping
    public List<AdoptablePet> getAll() {
        return adoptablePetRepo.findAll();
    }

    // POST /api/adoptable-pets — Add a new adoptable pet (for admin)
    @PostMapping
    public AdoptablePet add(@RequestBody AdoptablePet pet) {
        return adoptablePetRepo.save(pet);
    }

    // DELETE /api/adoptable-pets/{id} — Remove a pet from adoption (when adopted)
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        if (!adoptablePetRepo.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        adoptablePetRepo.deleteById(id);
        return ResponseEntity.ok("Pet removed");
    }
}