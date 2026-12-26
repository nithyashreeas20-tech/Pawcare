package com.petcare.petcare_backend.controller;
// ================================================================
// FILE: src/main/java/com/petcare/controller/BoardingController.java
// ================================================================

import com.petcare.petcare_backend.model.Boarding;
import com.petcare.petcare_backend.repository.BoardingRepository;
import com.petcare.petcare_backend.repository.PetRepository;
import com.petcare.petcare_backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/boarding")
@CrossOrigin(origins = "*")
public class BoardingController {

    @Autowired private BoardingRepository boardRepo;
    @Autowired private PetRepository      petRepo;
    @Autowired private UserRepository     userRepo;

    // POST /api/boarding — Submit boarding request
    @PostMapping
    public ResponseEntity<Boarding> create(@RequestBody Boarding b) {
        b.setStatus("Pending");
        return ResponseEntity.ok(boardRepo.save(b));
    }

    // GET /api/boarding/user/5 — User's own bookings
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Map<String, Object>>> getByUser(@PathVariable Long userId) {
        return ResponseEntity.ok(buildBoardingResponse(boardRepo.findByUserIdOrderByCheckInDateDesc(userId)));
    }

    // GET /api/boarding/all — All bookings (Admin only)
    @GetMapping("/all")
    public ResponseEntity<List<Map<String, Object>>> getAll() {
        return ResponseEntity.ok(buildBoardingResponse(boardRepo.findAll()));
    }

    // Helper: adds pet name to each boarding record for display
    private List<Map<String, Object>> buildBoardingResponse(List<Boarding> list) {
        List<Map<String, Object>> result = new ArrayList<>();
        for (Boarding b : list) {
            Map<String, Object> row = new LinkedHashMap<>();
            row.put("id",              b.getId());
            row.put("userId",          b.getUserId());
            row.put("petId",           b.getPetId());
            row.put("checkInDate",     b.getCheckInDate());
            row.put("checkOutDate",    b.getCheckOutDate());
            row.put("roomType",        b.getRoomType());
            row.put("roomNumber",      b.getRoomNumber());
            row.put("amount",          b.getAmount());
            row.put("status",          b.getStatus());
            if (b.getPetId() != null)
                petRepo.findById(b.getPetId()).ifPresent(p -> row.put("petName", p.getName()));
            if (b.getUserId() != null)
                userRepo.findById(b.getUserId()).ifPresent(u -> {
                    row.put("ownerName", u.getName());
                    row.put("ownerPhone", u.getPhone());
                });
            result.add(row);
        }
        return result;
    }

    // PUT /api/boarding/5/assign-room — Admin assigns a room
    @PutMapping("/{id}/assign-room")
    public ResponseEntity<String> assignRoom(@PathVariable Long id, @RequestBody Map<String, String> body) {
        return boardRepo.findById(id).map(b -> {
            b.setRoomNumber(body.get("roomNumber"));
            b.setStatus("Approved");
            boardRepo.save(b);
            return ResponseEntity.ok("Room " + body.get("roomNumber") + " assigned");
        }).orElse(ResponseEntity.notFound().build());
    }

    // PUT /api/boarding/5/status — Update check-in or check-out status
    @PutMapping("/{id}/status")
    public ResponseEntity<String> updateStatus(@PathVariable Long id, @RequestBody Map<String, String> body) {
        return boardRepo.findById(id).map(b -> {
            b.setStatus(body.get("status"));
            boardRepo.save(b);
            return ResponseEntity.ok("Status updated to: " + body.get("status"));
        }).orElse(ResponseEntity.notFound().build());
    }

    // GET /api/boarding/rooms/status
    // Returns list of room numbers that are currently occupied
    // Used by the room map to colour rooms red or green
    @GetMapping("/rooms/status")
    public ResponseEntity<List<String>> getRoomStatus() {
        List<Boarding> active = boardRepo.findByStatusIn(Arrays.asList("Approved", "Checked-In"));
        List<String> occupiedRooms = active.stream()
            .filter(b -> b.getRoomNumber() != null)
            .map(Boarding::getRoomNumber)
            .collect(Collectors.toList());
        return ResponseEntity.ok(occupiedRooms);
    }
}

