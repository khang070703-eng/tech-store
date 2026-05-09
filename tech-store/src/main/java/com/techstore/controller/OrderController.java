package com.techstore.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class OrderController {

    @GetMapping("/order/{id}")
    public Map<String, Object> getOrder(@PathVariable int id) {

        Map<String, Object> response = new HashMap<>();

        response.put("orderId", id);
        response.put("productName", "Laptop");
        response.put("price", 1000);

        return response;
    }
}