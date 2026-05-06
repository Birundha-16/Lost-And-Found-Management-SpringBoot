package com.lostandfound.controller;

import com.lostandfound.model.User;
import com.lostandfound.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "*")
public class UserController {

    @Autowired
    private UserService userService;

    // POST /api/users/register
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody Map<String, String> body) {
        try {
            String name = body.get("name");
            String contact = body.get("contact");
            String password = body.get("password");

            if (name == null || contact == null || password == null) {
                return ResponseEntity.badRequest().body(Map.of("error", "name, contact, password are required"));
            }

            User user = userService.register(name, contact, "NORMAL", password);
            return ResponseEntity.ok(Map.of(
                "message", "Registration successful",
                "userId", user.getUserId(),
                "name", user.getName(),
                "userType", user.getUserType()
            ));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    // POST /api/users/login
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> body) {
        String userId = body.get("userId");
        String password = body.get("password");

        Optional<User> userOpt = userService.login(userId, password);
        if (userOpt.isEmpty()) {
            return ResponseEntity.status(401).body(Map.of("error", "Invalid userId or password"));
        }

        User user = userOpt.get();
        return ResponseEntity.ok(Map.of(
            "message", "Login successful",
            "userId", user.getUserId(),
            "name", user.getName(),
            "userType", user.getUserType(),
            "contact", user.getContact()
        ));
    }

    // GET /api/users/{userId}
    @GetMapping("/{userId}")
    public ResponseEntity<?> getUser(@PathVariable String userId) {
        return userService.findByUserId(userId)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    // GET /api/users
    @GetMapping
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    // PUT /api/users/{userId}/profile
    @PutMapping("/{userId}/profile")
    public ResponseEntity<?> updateProfile(@PathVariable String userId, @RequestBody Map<String, String> body) {
        try {
            User updated = userService.updateProfile(userId, body.get("address"), body.get("alternateContact"));
            return ResponseEntity.ok(updated);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }
}
