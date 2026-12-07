package com.benefitiq.pojo;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Represents a cardholder's available benefit
 */
@Entity
@Table(name = "benefits")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Benefit {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String cardMemberId;
    
    @Column(nullable = false)
    private String benefitType;  // DINING, TRAVEL, CASHBACK, etc.
    
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal entitlementValue;
    
    @Column(precision = 10, scale = 2)
    private BigDecimal redeemedValue = BigDecimal.ZERO;
    
    @Column(nullable = false)
    private LocalDate expiryDate;
    
    @Column(length = 500)
    private String description;
    
    @Column(length = 1000)
    private String terms;
    
    private Boolean isActive = true;
    
    @Column(updatable = false)
    private LocalDateTime createdAt;
    
    private LocalDateTime updatedAt;
    
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }
    
    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
    
    @Transient
    public BigDecimal getRemainingValue() {
        return entitlementValue.subtract(redeemedValue);
    }
    
    @Transient
    public long getDaysUntilExpiry() {
        return java.time.temporal.ChronoUnit.DAYS.between(LocalDate.now(), expiryDate);
    }
}
