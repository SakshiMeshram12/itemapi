package com.example.itemapi.controller;

import com.example.itemapi.model.Item;
import com.example.itemapi.service.ItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/items")
public class ItemController {

    @Autowired
    private ItemService itemService;

    // Add New Item
    @PostMapping
    public ResponseEntity<?> addItem(@RequestBody Item item) {

        // Input Validation
        if (item.getName() == null || item.getName().isEmpty()) {
            return ResponseEntity.badRequest()
                    .body("Item name is required");
        }

        if (item.getPrice() <= 0) {
            return ResponseEntity.badRequest()
                    .body("Price must be greater than 0");
        }

        Item savedItem = itemService.addItem(item);

        return ResponseEntity.ok(savedItem);
    }

    // Get Item by ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getItem(@PathVariable int id) {

        Item item = itemService.getItemById(id);

        if (item == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(item);
    }
}