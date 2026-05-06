package com.lostandfound.controller;

import com.lostandfound.model.Item;
import com.lostandfound.service.ItemService;
import com.lostandfound.service.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/items")
@CrossOrigin(origins = "*")
public class ItemController {

    @Autowired
    private ItemService itemService;

    @Autowired
    private NotificationService notificationService;

    // POST /api/items
    @PostMapping
    public ResponseEntity<?> createItem(@RequestBody Item item) {
        try {
            Item created = itemService.createItem(item);
            notificationService.addNotification(item.getUserId(),
                "Your " + item.getRole().toLowerCase() + " item (" + created.getItemId() + ") has been reported.", "INFO");
            return ResponseEntity.ok(created);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    // GET /api/items
    @GetMapping
    public ResponseEntity<List<Item>> getAllItems() {
        return ResponseEntity.ok(itemService.getAllItems());
    }

    // GET /api/items/{itemId}
    @GetMapping("/{itemId}")
    public ResponseEntity<?> getItem(@PathVariable String itemId) {
        return itemService.findByItemId(itemId)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    // GET /api/items/user/{userId}
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Item>> getItemsByUser(@PathVariable String userId) {
        return ResponseEntity.ok(itemService.findByUserId(userId));
    }

    // GET /api/items/role/{role}  (LOST or FOUND)
    @GetMapping("/role/{role}")
    public ResponseEntity<List<Item>> getItemsByRole(@PathVariable String role) {
        return ResponseEntity.ok(itemService.findByRole(role.toUpperCase()));
    }

    // GET /api/items/status/{status}
    @GetMapping("/status/{status}")
    public ResponseEntity<List<Item>> getItemsByStatus(@PathVariable String status) {
        return ResponseEntity.ok(itemService.findByStatus(status.toUpperCase()));
    }

    // GET /api/items/search?keyword=phone
    @GetMapping("/search")
    public ResponseEntity<List<Item>> searchItems(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String location,
            @RequestParam(required = false) String type) {

        List<Item> results;
        if (keyword != null) {
            results = itemService.searchByKeyword(keyword);
        } else if (location != null) {
            results = itemService.searchByLocation(location);
        } else if (type != null) {
            results = itemService.searchByType(type);
        } else {
            results = itemService.getAllItems();
        }
        return ResponseEntity.ok(results);
    }

    // PUT /api/items/{itemId}/status
    @PutMapping("/{itemId}/status")
    public ResponseEntity<?> updateStatus(@PathVariable String itemId, @RequestBody Map<String, String> body) {
        try {
            Item updated = itemService.updateStatus(itemId, body.get("status"), body.get("adminId"), body.get("remarks"));
            return ResponseEntity.ok(updated);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    // DELETE /api/items/{itemId}
    @DeleteMapping("/{itemId}")
    public ResponseEntity<?> deleteItem(@PathVariable String itemId) {
        itemService.deleteItem(itemId);
        return ResponseEntity.ok(Map.of("message", "Item deleted"));
    }

    // GET /api/items/expired?days=30
    @GetMapping("/expired")
    public ResponseEntity<List<Item>> getExpiredItems(@RequestParam(defaultValue = "30") int days) {
        return ResponseEntity.ok(itemService.findExpiredItems(days));
    }
}
