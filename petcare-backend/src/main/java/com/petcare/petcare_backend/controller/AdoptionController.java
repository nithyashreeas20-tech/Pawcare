package com.petcare.petcare_backend.controller;
// ================================================================
// FILE: src/main/java/com/petcare/controller/AdoptionController.java
// ================================================================
import com.petcare.petcare_backend.model.Adoption;
import com.petcare.petcare_backend.model.Bill;
import com.petcare.petcare_backend.model.Pet;
import com.petcare.petcare_backend.repository.AdoptionRepository;
import com.petcare.petcare_backend.repository.BillRepository;
import com.petcare.petcare_backend.repository.PetRepository;
import com.petcare.petcare_backend.repository.AdoptablePetRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/adoptions")
@CrossOrigin(origins = "*")
public class AdoptionController {

    @Autowired private AdoptionRepository adoptRepo;
    @Autowired private PetRepository petRepo;
    @Autowired private AdoptablePetRepository adoptablePetRepo;
    @Autowired private BillRepository billRepo;

    // POST /api/adoptions — User submits an adoption application
    @PostMapping
    public ResponseEntity<Adoption> apply(@RequestBody Adoption a) {
        a.setStatus("Pending");
        return ResponseEntity.ok(adoptRepo.save(a));
    }

    // GET /api/adoptions — Admin views all applications
    @GetMapping
    public List<Adoption> getAll() { return adoptRepo.findAll(); }

    @GetMapping("/user/{userId}")
    public List<Adoption> getByUser(@PathVariable Long userId) {
        return adoptRepo.findAll().stream().filter(a -> userId.equals(a.getUserId())).toList();
    }

    // PUT /api/adoptions/5/approve — Admin approves
    @PutMapping("/{id}/approve")
public ResponseEntity<String> approve(@PathVariable Long id) {
    return adoptRepo.findById(id).map(a -> {
        // 1. Create the new Pet record for the user
        Pet newPet = new Pet();
        newPet.setUserId(a.getUserId());
        newPet.setName(a.getPetName());
        newPet.setSpecies(a.getPetSpecies());
        newPet.setBreed(a.getPetBreed());
        newPet.setAge(a.getPetAge());
        newPet.setGender(a.getPetGender());
        petRepo.save(newPet);

        // 2. Remove from the "Available for Adoption" list
        if (a.getAdoptablePetId() != null) {
            adoptablePetRepo.deleteById(a.getAdoptablePetId());
        }

        // 3. IMPORTANT: Update status to "Approved" instead of deleting the request
        a.setStatus("Approved");
        adoptRepo.save(a); // This keeps it in the admin table with the new status
        createPendingAdoptionBill(a);

        return ResponseEntity.ok("Approved and pet added to user's pets");
    }).orElse(ResponseEntity.notFound().build());
}

    @PutMapping("/{id}/reject")
    public ResponseEntity<String> reject(@PathVariable Long id) {
        return adoptRepo.findById(id).map(a -> {
            a.setStatus("Rejected");
            adoptRepo.save(a);
            return ResponseEntity.ok("Adoption request rejected");
        }).orElse(ResponseEntity.notFound().build());
    }

    private void createPendingAdoptionBill(Adoption a) {
        boolean exists = billRepo.findAll().stream()
            .anyMatch(b -> a.getId().equals(b.getAdoptionId()) && !"Paid".equals(b.getStatus()));
        if (exists) return;

        Bill bill = new Bill();
        bill.setUserId(a.getUserId());
        bill.setAdoptionId(a.getId());
        bill.setServiceType("Adoption");
        bill.setAmount(500.0);
        bill.setStatus("Pending");
        billRepo.save(bill);
    }
}
