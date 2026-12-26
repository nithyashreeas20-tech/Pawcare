package com.petcare.petcare_backend.controller;
// ================================================================
// FILE: src/main/java/com/petcare/controller/PetController.java
// PURPOSE: Handles all pet-related HTTP requests
// ================================================================
import com.petcare.petcare_backend.model.Pet;
import com.petcare.petcare_backend.repository.PetRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pets")
@CrossOrigin(origins = "*")
public class PetController {

    @Autowired
    private PetRepository petRepo;

    // ── REGISTER PET ──
    // URL:    POST http://localhost:8080/api/pets
    // Called: When pet-register.html form is submitted
    // Receives: Pet JSON object
    // Returns:  Saved pet object (with auto-generated id)
    @PostMapping
    public ResponseEntity<Pet> registerPet(@RequestBody Pet pet) {
        Pet saved = petRepo.save(pet);  // save to database + get back the saved object with ID
        return ResponseEntity.ok(saved);
    }

    // ── GET ALL PETS FOR A USER ──
    // URL:    GET http://localhost:8080/api/pets/user/5
    //         (replace 5 with the user's actual ID)
    // Called: When dashboard or pet-register page loads
    // Returns: Array of pet objects
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Pet>> getPetsByUser(@PathVariable Long userId) {
        // @PathVariable extracts the userId number from the URL
        List<Pet> pets = petRepo.findByUserId(userId);
        return ResponseEntity.ok(pets);
    }

    // ── GET ONE PET BY ID ──
    // URL:    GET http://localhost:8080/api/pets/3
    // Returns: Single pet object or 404 if not found
    @GetMapping("/{id}")
    public ResponseEntity<Pet> getPetById(@PathVariable Long id) {
        return petRepo.findById(id)
            .map(ResponseEntity::ok)                  // if found, return 200 + pet
            .orElse(ResponseEntity.notFound().build()); // if not found, return 404
    }

    // ── DELETE PET ──
    // URL: DELETE http://localhost:8080/api/pets/3
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletePet(@PathVariable Long id) {
        if (!petRepo.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        petRepo.deleteById(id);
        return ResponseEntity.ok("Pet removed successfully");
    }
}