package com.petcare.petcare_backend.controller;

// ================================================================
// FILE: src/main/java/com/petcare/controller/UserController.java
// PURPOSE: Handles HTTP requests for user registration and login
//
// How it works:
//   Browser/HTML → sends HTTP request → this controller receives it
//   Controller → calls repository → repository talks to MySQL
//   MySQL → sends data back → controller returns response to browser
// ================================================================
import com.petcare.petcare_backend.model.User;
import com.petcare.petcare_backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

// @RestController = this class handles HTTP requests, returns JSON
// @RequestMapping = all URLs in this class start with /api/users
// @CrossOrigin = allows your HTML pages to call this backend
//               (without this, browser blocks the request for security)
@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "*")
public class UserController {

    // @Autowired = Spring automatically creates and injects UserRepository
    // We don't need to write: UserRepository userRepo = new UserRepository()
    @Autowired
    private UserRepository userRepo;

    // ── REGISTER ──
    // URL: POST http://localhost:8080/api/users/register
    // Called: When user submits the registration form
    // Receives: JSON body { "name":"John", "email":"john@test.com",
    // "password":"1234", "phone":"+919876543210" }
    // Returns: JSON { "message": "Registration successful!" }
    @PostMapping("/register")
    public ResponseEntity<Map<String, String>> register(@RequestBody User user) {

        // Create response map (key-value pairs sent back as JSON)
        Map<String, String> response = new HashMap<>();

        // Validate email format and require Gmail accounts
        if (user.getEmail() == null || !user.getEmail().matches("(?i)^[^\\s@]+@gmail\\.com$")) {
            response.put("message", "Enter a correct email");
            return ResponseEntity.badRequest().body(response);
        }

        // Validate phone number (must have country code + 10 digits)
        if (user.getPhone() != null && !user.getPhone().isEmpty()) {
            // Phone should be in format: +CCXXXXXXXXXX (country code + 10 digits)
            if (!user.getPhone().matches("^\\+\\d{1,3}\\d{10}$")) {
                response.put("message", "Phone number must be in format: country code + 10 digits!");
                return ResponseEntity.badRequest().body(response);
            }
        }

        // Check if email already exists in database
        if (userRepo.findByEmail(user.getEmail()) != null) {
            response.put("message", "Email already registered!");
            return ResponseEntity.badRequest().body(response); // returns 400 error
        }

        // TODO: In production, hash the password before saving!
        // Example: user.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepo.save(user); // saves to database

        response.put("message", "Registration successful!");
        return ResponseEntity.ok(response); // returns 200 OK
    }

    // ── LOGIN ──
    // URL: POST http://localhost:8080/api/users/login
    // Called: When user submits the login form
    // Receives: JSON body { "email":"john@test.com", "password":"1234" }
    // Returns: Full user object as JSON (id, name, email, role)
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User loginData) {

        // Find user by email in the database
        User found = userRepo.findByEmail(loginData.getEmail());

        // Check if user exists AND password matches
        if (found != null && found.getPassword().equals(loginData.getPassword())) {
            // Login successful — return user details so frontend can store them
            // The HTML login.js saves: result.id, result.name, result.email, result.role
            return ResponseEntity.ok(found);
        }

        // Wrong email or password
        Map<String, String> err = new HashMap<>();
        err.put("message", "Invalid email or password");
        return ResponseEntity.status(401).body(err); // 401 = Unauthorized
    }

    // ADD TO UserController.java — Get all users (Admin only)
    @GetMapping
    public List<User> getAllUsers() {
        return userRepo.findAll();
    }

    // ADD TO UserController.java — Delete a user
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable Long id) {
        if (!userRepo.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        userRepo.deleteById(id);
        return ResponseEntity.ok("User deleted");
    }

}
