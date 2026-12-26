package com.petcare.petcare_backend.repository;
// ================================================================
// FILE: src/main/java/com/petcare/repository/OrderItemRepository.java
// ================================================================
import com.petcare.petcare_backend.model.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
    List<OrderItem> findByOrderId(Long orderId);
}