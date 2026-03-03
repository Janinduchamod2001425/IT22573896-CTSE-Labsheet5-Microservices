package com.sliit.item_service.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/items")
public class ItemController {

    private List<Map<String, Object>> items = new ArrayList<>();
    private int idCounter = 1;

    public ItemController() {
        // Default items
        addInitialItem("Book");
        addInitialItem("Laptop");
        addInitialItem("Phone");
    }

    private void addInitialItem(String name) {
        Map<String, Object> item = new HashMap<>();
        item.put("id", idCounter++);
        item.put("name", name);
        items.add(item);
    }

    // GET /items
    @GetMapping
    public List<Map<String, Object>> getItems() {
        return items;
    }

    // GET /items/{id}
    @GetMapping("/{id}")
    public ResponseEntity<?> getItem(@PathVariable int id) {
        return items.stream()
                .filter(item -> item.get("id").equals(id))
                .findFirst()
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /items
    @PostMapping
    public ResponseEntity<Map<String, Object>> addItem(@RequestBody Map<String, String> request) {
        Map<String, Object> item = new HashMap<>();
        item.put("id", idCounter++);
        item.put("name", request.get("name"));

        items.add(item);
        return ResponseEntity.status(HttpStatus.CREATED).body(item);
    }
}