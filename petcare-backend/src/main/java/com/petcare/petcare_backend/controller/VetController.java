package com.petcare.petcare_backend.controller;
// ================================================================
// FILE: src/main/java/com/petcare/controller/VetController.java
// ================================================================
import com.petcare.petcare_backend.model.Vet;
import com.petcare.petcare_backend.repository.VetRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/vets")
@CrossOrigin(origins = "*")
public class VetController {

    @Autowired
    private VetRepository vetRepo;

    // GET /api/vets → Returns all vets as a JSON array
    // Called by: book-appointment.html to show vet cards
    @GetMapping
    public List<Vet> getAllVets() {
        return vetRepo.findAll();
    }

    // POST /api/vets → Add a new vet (Admin only)
    // Called by: vet-register.html
    @PostMapping
    public ResponseEntity<Vet> addVet(@RequestBody Vet vet) {
        return ResponseEntity.ok(vetRepo.save(vet));
    }

    // GET /api/vets/5 → Get one vet by ID
    @GetMapping("/{id}")
    public ResponseEntity<Vet> getVet(@PathVariable Long id) {
        return vetRepo.findById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    // Inside your VetController class...

@DeleteMapping("/{id}") // Removed /api/vets from here
public ResponseEntity<String> deleteVet(@PathVariable Long id) {
    if (vetRepo.existsById(id)) {
        vetRepo.deleteById(id);
        return ResponseEntity.ok("Vet deleted");
    } else {
        return ResponseEntity.notFound().build();
    }
}

}