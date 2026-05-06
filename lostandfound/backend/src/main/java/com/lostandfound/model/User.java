package com.lostandfound.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(unique = true)
    private String userId;

    private String name;
    private String contact;
    private String userType; // ADMIN, NORMAL
    private String password;
    private String address;
    private String alternateContact;
    private LocalDateTime registrationDate;
    private int rating;
    private int totalRatings;

    public User() {}

    public User(String name, String contact, String userType, String password) {
        this.name = name;
        this.contact = contact;
        this.userType = userType;
        this.password = password;
        this.registrationDate = LocalDateTime.now();
        this.rating = 0;
        this.totalRatings = 0;
        this.address = "";
        this.alternateContact = "";
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getContact() { return contact; }
    public void setContact(String contact) { this.contact = contact; }

    public String getUserType() { return userType; }
    public void setUserType(String userType) { this.userType = userType; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getAlternateContact() { return alternateContact; }
    public void setAlternateContact(String alternateContact) { this.alternateContact = alternateContact; }

    public LocalDateTime getRegistrationDate() { return registrationDate; }
    public void setRegistrationDate(LocalDateTime registrationDate) { this.registrationDate = registrationDate; }

    public int getRating() { return rating; }
    public void setRating(int rating) { this.rating = rating; }

    public int getTotalRatings() { return totalRatings; }
    public void setTotalRatings(int totalRatings) { this.totalRatings = totalRatings; }

    public void addRating(int newRating) {
        this.rating = (this.rating * this.totalRatings + newRating) / (this.totalRatings + 1);
        this.totalRatings++;
    }
}
