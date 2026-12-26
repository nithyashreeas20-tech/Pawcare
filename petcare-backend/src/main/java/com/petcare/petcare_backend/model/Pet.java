package com.petcare.petcare_backend.model;
// ================================================================
// FILE: src/main/java/com/petcare/model/Pet.java
// PURPOSE: Represents the "pets" table in MySQL
// Each pet is linked to a user via userId (foreign key)
// ================================================================
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "pets")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Pet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // This links each pet to its owner (the users table)
    // @Column(name="user_id") tells Hibernate which DB column to use
    @Column(name = "user_id")
    private Long userId;

    @Column(nullable = false)
    private String name;     // e.g. "Buddy"

    private String species;  // e.g. "Dog", "Cat", "Rabbit"
    private String breed;    // e.g. "Golden Retriever"
    private Integer age;     // in years
    private String gender;   // "Male" or "Female"
    private Double weight;   // in kg

    // Extra health info fields
    private String color;
    private String microchip;
    private String allergies;
}
