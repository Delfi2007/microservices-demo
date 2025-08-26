package com.example.order.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClient;

import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    // RestClient is auto-configured in Spring Boot 3.3+
    private final RestClient client;

    public OrderController(RestClient.Builder builder) {
        // points to inventory-service
        this.client = builder.baseUrl("http://localhost:8081").build();
    }

    @GetMapping("/ping")
    public String ping() {
        return "order-service is up";
    }

    // Example: creates a pretend order after checking inventory
    @GetMapping("/create/{sku}")
    public Map<String, Object> create(@PathVariable String sku) {
        Map<?, ?> inv = client.get()
                .uri("/api/inventory/{sku}", sku)
                .retrieve()
                .body(Map.class);

        return Map.of(
            "orderId", UUID.randomUUID().toString(),
            "item", sku,
            "inventoryResponse", inv
        );
    }
}
