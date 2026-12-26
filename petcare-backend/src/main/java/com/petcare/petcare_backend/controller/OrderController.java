package com.petcare.petcare_backend.controller;
// ================================================================
// FILE: src/main/java/com/petcare/controller/OrderController.java
// ================================================================
import com.petcare.petcare_backend.model.*;
import com.petcare.petcare_backend.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = "*")
public class OrderController {

    @Autowired private OrderRepository     orderRepo;
    @Autowired private OrderItemRepository itemRepo;
    @Autowired private ProductRepository   productRepo;
    @Autowired private BillRepository      billRepo;

    // POST /api/orders — Place a shop order
    // Expects JSON: { userId, totalAmount, items:[{productId, quantity, price}] }
    @PostMapping
    public ResponseEntity<Order> placeOrder(@RequestBody Map<String, Object> body) {

        // Create the Order record
        Order order = new Order();
        order.setUserId(Long.valueOf(body.get("userId").toString()));
        order.setTotalAmount(Double.valueOf(body.get("totalAmount").toString()));
        order.setStatus("Placed");
        Order saved = orderRepo.save(order);

        // Create OrderItem records for each item in the cart
        @SuppressWarnings("unchecked")
        List<Map<String, Object>> items = (List<Map<String, Object>>) body.get("items");
        for (Map<String, Object> item : items) {
            OrderItem oi = new OrderItem();
            oi.setOrderId(saved.getId());
            oi.setProductId(Long.valueOf(item.get("productId").toString()));
            oi.setQuantity(Integer.valueOf(item.get("quantity").toString()));
            oi.setPrice(Double.valueOf(item.get("price").toString()));
            itemRepo.save(oi);

            // Reduce stock for each purchased product
            Long productId = Long.valueOf(item.get("productId").toString());
            Integer qty    = Integer.valueOf(item.get("quantity").toString());
            productRepo.findById(productId).ifPresent(p -> {
                p.setStock(Math.max(0, p.getStock() - qty));
                productRepo.save(p);
            });
        }

        // Auto-create a bill for this order
        Bill bill = new Bill();
        bill.setUserId(saved.getUserId());
        bill.setServiceType("Shop Order");
        bill.setAmount(saved.getTotalAmount());
        bill.setStatus("Pending");
        billRepo.save(bill);

        return ResponseEntity.ok(saved);
    }
}