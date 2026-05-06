package com.lostandfound.service;

import com.lostandfound.model.User;
import com.lostandfound.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    private static final AtomicInteger normalCounter = new AtomicInteger(1);
    private static final AtomicInteger adminCounter = new AtomicInteger(1);

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
        // Sync counters from DB
        long normalCount = userRepository.findAll().stream().filter(u -> "NORMAL".equals(u.getUserType())).count();
        long adminCount = userRepository.findAll().stream().filter(u -> "ADMIN".equals(u.getUserType())).count();
        normalCounter.set((int) normalCount + 1);
        adminCounter.set((int) adminCount + 1);
    }

    public User register(String name, String contact, String userType, String password) {
        if ("ADMIN".equals(userType)) {
            throw new RuntimeException("Cannot create admin users through registration!");
        }
        User user = new User(name, contact, userType, password);
        user.setUserId("USR" + String.format("%03d", normalCounter.getAndIncrement()));
        return userRepository.save(user);
    }

    public Optional<User> login(String userId, String password) {
        return userRepository.findByUserIdAndPassword(userId, password);
    }

    public Optional<User> findByUserId(String userId) {
        return userRepository.findByUserId(userId);
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public User updateProfile(String userId, String address, String alternateContact) {
        User user = userRepository.findByUserId(userId)
            .orElseThrow(() -> new RuntimeException("User not found"));
        if (address != null) user.setAddress(address);
        if (alternateContact != null) user.setAlternateContact(alternateContact);
        return userRepository.save(user);
    }

    public void createDefaultAdmin() {
        boolean adminExists = userRepository.findAll().stream()
            .anyMatch(u -> "ADMIN".equals(u.getUserType()));
        if (!adminExists) {
            User admin = new User("System Admin", "admin@system.com", "ADMIN", "admin123");
            admin.setUserId("ADM001");
            userRepository.save(admin);
        }
    }

    public long countUsers() { return userRepository.count(); }
}
