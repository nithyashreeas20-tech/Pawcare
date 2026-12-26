package com.petcare.petcare_backend.repository;
// ================================================================
// FILE: src/main/java/com/petcare/repository/ProductRepository.java
// ================================================================
import com.petcare.petcare_backend.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {
    // Find all products in a specific category
    List<Product> findByCategory(String category);
}

