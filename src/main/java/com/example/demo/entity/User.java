package com.example.demo.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "full_name")
    private String fullName;

    @Column(unique = true, nullable = false)
    private String username;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    private String role; // ADMIN, USER

    @Column(unique = true)
    private String email;

    private String phone;

    // ===== Getter & Setter =====

    public Long getId() { return id; }

    // FULL NAME
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    // USERNAME
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    // PASSWORD
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    // ROLE
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    // EMAIL
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    // PHONE
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
}