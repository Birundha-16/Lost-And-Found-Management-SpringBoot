package com.lostandfound.controller;

import com.lostandfound.model.Notification;
import com.lostandfound.service.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/notifications")
@CrossOrigin(origins = "*")
public class NotificationController {

    @Autowired
    private NotificationService notificationService;

    // GET /api/notifications/{userId}
    @GetMapping("/{userId}")
    public ResponseEntity<List<Notification>> getUserNotifications(@PathVariable String userId) {
        return ResponseEntity.ok(notificationService.getUserNotifications(userId));
    }

    // GET /api/notifications/{userId}/unread
    @GetMapping("/{userId}/unread")
    public ResponseEntity<List<Notification>> getUnreadNotifications(@PathVariable String userId) {
        return ResponseEntity.ok(notificationService.getUnreadNotifications(userId));
    }

    // PUT /api/notifications/{userId}/mark-read
    @PutMapping("/{userId}/mark-read")
    public ResponseEntity<?> markAllRead(@PathVariable String userId) {
        notificationService.markAllRead(userId);
        return ResponseEntity.ok(Map.of("message", "All notifications marked as read"));
    }

    // POST /api/notifications
    @PostMapping
    public ResponseEntity<?> addNotification(@RequestBody Map<String, String> body) {
        Notification n = notificationService.addNotification(
            body.get("userId"), body.get("message"), body.get("type"));
        return ResponseEntity.ok(n);
    }
}
