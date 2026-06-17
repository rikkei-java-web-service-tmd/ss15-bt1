package com.example.globalconnect_security;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AdminController {

    @GetMapping("/")
    String home() {
        return "Welcome to SmartRetail Hub Homepage";
    }

    @GetMapping("/public/products")
    String getPublicProducts() {
        return "List of public products";
    }

    @GetMapping("/admin/orders")
    String getOrders() {
        return "List of all orders (ADMIN only)";
    }

    @GetMapping("/user/profile")
    String userProfile() {
        return "User Profile Page";
    }
}
