package com.example.inventory.controller;

import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/inventory")
public class InventoryController {

    @GetMapping("/{sku}")
    public Map<String, Object> bySku(@PathVariable String sku) {
        // dummy data for learning
        int qty = Math.abs(sku.hashCode()) % 100; // 0..99
        boolean inStock = qty > 0;
        return Map.of(
            "sku", sku,
            "inStock", inStock,
            "quantity", qty
        );
    }

    @GetMapping("/ping")
    public String ping() {
        return "inventory-service is up";
    }
}
