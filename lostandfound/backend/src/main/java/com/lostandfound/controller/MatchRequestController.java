package com.lostandfound.controller;

import com.lostandfound.model.Item;
import com.lostandfound.model.MatchRequest;
import com.lostandfound.service.ItemService;
import com.lostandfound.service.MatchRequestService;
import com.lostandfound.service.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/requests")
@CrossOrigin(origins = "*")
public class MatchRequestController {

    @Autowired private MatchRequestService matchRequestService;
    @Autowired private ItemService itemService;
    @Autowired private NotificationService notificationService;

    // POST /api/requests
    @PostMapping
    public ResponseEntity<?> createRequest(@RequestBody Map<String, String> body) {
        try {
            MatchRequest req = matchRequestService.createRequest(
                body.get("lostItemId"), body.get("foundItemId"), body.get("requesterId"));
            notificationService.addNotification(body.get("requesterId"),
                "Match request " + req.getRequestId() + " submitted for admin review.", "MATCH");
            return ResponseEntity.ok(req);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    // GET /api/requests
    @GetMapping
    public ResponseEntity<List<MatchRequest>> getAllRequests() {
        return ResponseEntity.ok(matchRequestService.getAllRequests());
    }

    // GET /api/requests/pending
    @GetMapping("/pending")
    public ResponseEntity<List<MatchRequest>> getPendingRequests() {
        return ResponseEntity.ok(matchRequestService.findPendingRequests());
    }

    // GET /api/requests/{requestId}
    @GetMapping("/{requestId}")
    public ResponseEntity<?> getRequest(@PathVariable String requestId) {
        return matchRequestService.findByRequestId(requestId)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    // PUT /api/requests/{requestId}/approve
    @PutMapping("/{requestId}/approve")
    public ResponseEntity<?> approveRequest(@PathVariable String requestId, @RequestBody Map<String, String> body) {
        try {
            MatchRequest request = matchRequestService.updateStatus(requestId, "APPROVED");

            Item lostItem = itemService.findByItemId(request.getLostItemId()).orElseThrow();
            Item foundItem = itemService.findByItemId(request.getFoundItemId()).orElseThrow();

            lostItem.setStatus("MATCH_APPROVED");
            lostItem.setMatchedUserId(foundItem.getUserId());
            lostItem.setAdminId(body.get("adminId"));
            lostItem.setAdminRemarks("Match approved on " + LocalDateTime.now());
            itemService.updateItem(lostItem);

            foundItem.setStatus("MATCH_APPROVED");
            foundItem.setMatchedUserId(lostItem.getUserId());
            itemService.updateItem(foundItem);

            notificationService.addNotification(lostItem.getUserId(),
                "Your lost item " + lostItem.getItemId() + " has been matched!", "APPROVAL");
            notificationService.addNotification(foundItem.getUserId(),
                "Your found item " + foundItem.getItemId() + " has been matched!", "APPROVAL");

            return ResponseEntity.ok(Map.of("message", "Match approved successfully", "request", request));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    // PUT /api/requests/{requestId}/reject
    @PutMapping("/{requestId}/reject")
    public ResponseEntity<?> rejectRequest(@PathVariable String requestId) {
        try {
            MatchRequest request = matchRequestService.updateStatus(requestId, "REJECTED");
            notificationService.addNotification(request.getRequesterId(),
                "Your match request " + requestId + " was rejected by admin.", "APPROVAL");
            return ResponseEntity.ok(Map.of("message", "Match rejected", "request", request));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }
}
