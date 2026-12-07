package com.benefitiq.pojo;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Represents a credit card transaction
 */
@Entity
@Table(name = "transactions")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Transaction {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String cardMemberId;
    
    @Column(nullable = false)
    private String merchantName;
    
    @Column(nullable = false)
    private String merchantCategory;
    
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal amount;
    
    @Column(nullable = false)
    private LocalDateTime transactionDate;
    
    private String location;
    
    private Double latitude;
    
    private Double longitude;
    
    @Column(length = 50)
    private String status = "PENDING";  // PENDING, CLASSIFIED, PROCESSED
    
    @Column(precision = 5, scale = 2)
    private BigDecimal potentialGap;
    
    @Column(updatable = false)
    private LocalDateTime createdAt;
    
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        if (transactionDate == null) {
            transactionDate = LocalDateTime.now();
        }
    }
}
