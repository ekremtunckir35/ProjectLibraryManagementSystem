package com.library.management.domain.entity;

/*
Amaç: Sistemde kimlik doğrulama yapan kullanıcıları saklamak.User vs Member Farkı:

User: Sisteme giriş yapabilen kişi (login + password)
Member: Kütüphane üyesi (kitap ödünç alabilen)
Bir User aynı zamanda Member olabilir veya olmayabilir
 */

import com.library.management.domain.enums.Role;
import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

/**
 * Kullanıcı entity'si.
 * Sisteme giriş yapabilen kullanıcıları temsil eder.
 * Authentication ve authorization için kullanılır.
 */


@Entity
@Table(name="users",indexes = {
        @Index(name="idx_users_username ",columnList = "username"),
        @Index(name = "idx_users_email ", columnList = "email")
})
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_id")
    private Long userId;

    @Column(name ="username", unique = true, nullable = false, length = 50)
    private String username;

    @Column(name = "password_hash", unique = true, nullable = false, length = 255)
    private String passwordHash;

    @Column(name = "email", unique = true, nullable = false, length = 100)
    private  String email;

    @Enumerated(EnumType.STRING)
    @Column(name = "role", nullable = false,length = 20)
    private Role role;

    @Column(name = "enabled", nullable = false)
    private Boolean enabled = true;

    @Column(name = "account_non_expired", nullable = false)
    private Boolean accountNonLocked =true;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false,updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    //Constructors
    public User() {

    }

    public  User(String username,
                 String passwordHash,
                 String email,
                 Role role){
        this.username = username;
        this.passwordHash = passwordHash;
        this.email = email;
        this.role = role;
        this.enabled = true;
        this.accountNonLocked = true;

    }

    //Getters and Setters


    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public Boolean getEnabled() {
        return enabled;
    }

    public void setEnabled(Boolean enabled) {
        this.enabled = enabled;
    }

    public Boolean getAccountNonLocked() {
        return accountNonLocked;
    }

    public void setAccountNonLocked(Boolean accountNonLocked) {
        this.accountNonLocked = accountNonLocked;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}
