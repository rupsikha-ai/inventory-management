package com.example.inventory_management;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class InventoryController {

    @GetMapping("/")
    public String home() {
        return "Inventory Management Application is Running Successfully!";
    }

    @GetMapping("/health")
    public String health() {
        return "Application Status: UP";
    }
}
