package com.petcare.petcare_backend.repository;
// ================================================================
// FILE: src/main/java/com/petcare/repository/UserRepository.java
// PURPOSE: Provides database operations for User
// JpaRepository gives us: save(), findAll(), findById(), delete()
// We add custom methods like findByEmail
// ================================================================
import com.petcare.petcare_backend.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

// JpaRepository<User, Long> means:
//   - We're working with the User table
//   - The primary key type is Long (the id field)
public interface UserRepository extends JpaRepository<User, Long> {

    // Spring auto-generates SQL from method name:
    // findByEmail → SELECT * FROM users WHERE email = ?
    User findByEmail(String email);
}
