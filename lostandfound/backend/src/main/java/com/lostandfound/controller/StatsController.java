package com.lostandfound.controller;

import com.lostandfound.model.Item;
import com.lostandfound.service.ItemService;
import com.lostandfound.service.MatchRequestService;
import com.lostandfound.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/stats")
@CrossOrigin(origins = "*")
public class StatsController {

    @Autowired private UserService userService;
    @Autowired private ItemService itemService;
    @Autowired private MatchRequestService matchRequestService;

    @GetMapping
    public ResponseEntity<Map<String, Object>> getStats() {
        Map<String, Object> stats = new HashMap<>();
        stats.put("totalUsers", userService.countUsers());
        stats.put("totalItems", itemService.countItems());
        stats.put("totalRequests", matchRequestService.countRequests());
        stats.put("lostItems", itemService.findByRole("LOST").size());
        stats.put("foundItems", itemService.findByRole("FOUND").size());
        stats.put("pendingMatches", matchRequestService.findPendingRequests().size());
        stats.put("exchanged", itemService.findByStatus("EXCHANGED").size());
        stats.put("urgentItems", itemService.getAllItems().stream().filter(Item::isUrgent).count());
        
        long total = itemService.countItems();
        long resolved = itemService.findByStatus("EXCHANGED").size();
        stats.put("successRate", total > 0 ? String.format("%.1f", (resolved * 100.0) / total) + "%" : "0%");
        
        return ResponseEntity.ok(stats);
    }
}
