package com.lostandfound;

import com.lostandfound.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LostAndFoundApplication implements CommandLineRunner {

    @Autowired
    private UserService userService;

    public static void main(String[] args) {
        SpringApplication.run(LostAndFoundApplication.class, args);
        System.out.println("\n==============================================");
        System.out.println("  Lost & Found REST API is RUNNING!");
        System.out.println("  Backend URL: http://localhost:8083");
        System.out.println("  Default Admin: ADM001 / admin123");
        System.out.println("==============================================\n");
    }

    @Override
    public void run(String... args) {
        userService.createDefaultAdmin();
    }
}
