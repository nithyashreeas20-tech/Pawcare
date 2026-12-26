package com.petcare.petcare_backend.controller;
// ================================================================
// FILE: src/main/java/com/petcare/controller/ProductController.java
// ================================================================
import com.petcare.petcare_backend.model.Product;
import com.petcare.petcare_backend.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "*")
public class ProductController {

    @Autowired private ProductRepository productRepo;

    // GET /api/products — All products (for shop page)
    @GetMapping
    public List<Product> getAllProducts() {
        return productRepo.findAll();
    }

    // GET /api/products?category=Food — Filter by category
    @GetMapping("/category/{category}")
    public List<Product> getByCategory(@PathVariable String category) {
        return productRepo.findByCategory(category);
    }

    // POST /api/products — Admin adds a new product
    @PostMapping
    public ResponseEntity<Product> addProduct(@RequestBody Product product) {
        return ResponseEntity.ok(productRepo.save(product));
    }

    // DELETE /api/products/5 — Admin removes a product
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable Long id) {
        if (!productRepo.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        productRepo.deleteById(id);
        return ResponseEntity.ok("Product deleted");
    }

    // PUT /api/products/5 ? Admin edits/restocks an existing product
    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProduct(@PathVariable Long id, @RequestBody Product product) {
        return productRepo.findById(id).map(existing -> {
            existing.setName(product.getName());
            existing.setCategory(product.getCategory());
            existing.setPrice(product.getPrice());
            existing.setStock(product.getStock());
            existing.setDescription(product.getDescription());
            return ResponseEntity.ok(productRepo.save(existing));
        }).orElse(ResponseEntity.notFound().build());
    }

    // PUT /api/products/5/stock — Update stock after purchase
    @PutMapping("/{id}/stock")
    public ResponseEntity<String> updateStock(@PathVariable Long id, @RequestBody java.util.Map<String, Integer> body) {
        return productRepo.findById(id).map(p -> {
            p.setStock(body.get("stock"));
            productRepo.save(p);
            return ResponseEntity.ok("Stock updated");
        }).orElse(ResponseEntity.notFound().build());
    }
}

