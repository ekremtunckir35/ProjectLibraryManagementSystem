package com.library.management.domain.entity;

import com.library.management.domain.enums.MembershipType;
import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Kütüphane üyesi entity'si.
 * Kitap ödünç alabilen kişileri temsil eder.
 */
@Entity
@Table(name = "members", indexes = {
        @Index(name = "idx_members_email", columnList = "email"),
        @Index(name = "idx_members_phone", columnList = "phone"),
        @Index(name = "idx_members_active", columnList = "active"),
        @Index(name = "idx_members_type", columnList = "membership_type")
})
public class Member {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "member_id")
    private Long memberId;

    /**
     * İlişkili User hesabı (opsiyonel)
     * Null ise: Üyenin sisteme giriş yetkisi yok
     */
    @OneToOne
    @JoinColumn(name = "user_id", unique = true)
    private User user;

    @Column(name = "first_name", nullable = false, length = 100)
    private String firstName;

    @Column(name = "last_name", nullable = false, length = 100)
    private String lastName;

    @Column(name = "phone", unique = true, length = 20)
    private String phone;

    // ✅ DÜZELTİLDİ: column name "email" olmalı, "active" değil!
    @Column(name = "email", unique = true, nullable = false, length = 100)
    private String email;

    @Column(name = "address", columnDefinition = "TEXT")
    private String address;

    // ✅ DÜZELTİLDİ: @Enumerated eklendi
    @Enumerated(EnumType.STRING)
    @Column(name = "membership_type", nullable = false, length = 20)
    private MembershipType membershipType;

    /**
     * Aynı anda ödünç alınabilecek maksimum kitap sayısı.
     * MembershipType'ın default değeri veya admin tarafından override edilmiş.
     */
    @Column(name = "borrow_limit", nullable = false)
    private Integer borrowLimit;

    /**
     * Üyelik aktif mi?
     * false: Üyelik sona ermiş veya askıya alınmış
     */
    @Column(name = "active", nullable = false)
    private Boolean active = true;

    @Column(name = "start_date", nullable = false)
    private LocalDate startDate;

    @Column(name = "end_date")
    private LocalDate endDate;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    // Constructors

    // ✅ DÜZELTİLDİ: Parametresiz constructor eklendi (JPA için gerekli)
    public Member() {
    }

    // ✅ DÜZELTİLDİ: memberId parametresi kaldırıldı (auto-generated)
    public Member(String firstName, String lastName, String email, String phone,
                  MembershipType membershipType, Integer borrowLimit,
                  LocalDate startDate, LocalDate endDate) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phone = phone;
        this.membershipType = membershipType;
        this.borrowLimit = borrowLimit;
        this.startDate = startDate;
        this.endDate = endDate;
        this.active = true;
    }

    // Business Logic Helper Methods

    /**
     * Üyelik şu anda geçerli mi kontrol eder
     */
    public boolean isMembershipValid() {
        if (!active) {
            return false;
        }

        LocalDate now = LocalDate.now();

        // Başlangıç tarihi gelecekte mi?
        if (startDate.isAfter(now)) {
            return false;
        }

        // Bitiş tarihi geçmiş mi?
        if (endDate != null && endDate.isBefore(now)) {
            return false;
        }

        return true;
    }

    /**
     * Üyenin tam adını döndürür
     */
    public String getFullName() {
        return firstName + " " + lastName;
    }

    // Getters and Setters

    public Long getMemberId() {
        return memberId;
    }

    public void setMemberId(Long memberId) {
        this.memberId = memberId;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public MembershipType getMembershipType() {
        return membershipType;
    }

    public void setMembershipType(MembershipType membershipType) {
        this.membershipType = membershipType;
    }

    public Integer getBorrowLimit() {
        return borrowLimit;
    }

    public void setBorrowLimit(Integer borrowLimit) {
        this.borrowLimit = borrowLimit;
    }

    public Boolean getActive() {
        return active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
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
