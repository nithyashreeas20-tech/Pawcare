package com.petcare.petcare_backend.model;
import jakarta.persistence.*;
import lombok.*;    

// ================================================================
// FILE: src/main/java/com/petcare/model/User.java
// PURPOSE: Represents the "users" table in MySQL
// Each field = one column in the database table
// ================================================================
// @Entity = Spring knows this class is a database table
@Entity
@Table(name = "users")
@Data               // Lombok: auto-creates getters, setters, toString, equals
@NoArgsConstructor  // Lombok: creates empty constructor: new User()
@AllArgsConstructor // Lombok: creates constructor with all fields
public class User {

    // @Id = this is the primary key column
    // @GeneratedValue = auto-increment (1, 2, 3, 4...)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)           // name is required (NOT NULL in DB)
    private String name;

    @Column(unique = true, nullable = false)  // email must be unique + required
    private String email;

    @Column(nullable = false)
    private String password = "ubkl tfdz ouaa bhju";

    private String phone;

    // Default value = "USER" — unless specified otherwise
    private String role = "USER";
}
