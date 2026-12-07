package com.benefitiq.pojo;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Represents the computed unclaimed value and gap analytics
 */
@Entity
@Table(name = "gap_scores")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class GapScore {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String cardMemberId;
    
    @Column(nullable = false)
    private String benefitCategory;
    
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal unclaimedValue;
    
    @Column(nullable = false, precision = 5, scale = 4)
    private Double probabilityScore;  // 0.0 to 1.0
    
    @Column(precision = 5, scale = 2)
    private Double spendRecencyScore;  // 0 to 100
    
    @Column(precision = 5, scale = 2)
    private Double categoryFrequencyScore;  // 0 to 100
    
    @Column(precision = 5, scale = 2)
    private Double redemptionHistoryScore;  // 0 to 100
    
    @Column(nullable = false)
    private LocalDateTime calculatedAt;
    
    private Long transactionId;
    
    private Long benefitId;
    
    @Column(length = 1000)
    private String recommendation;
    
    private Boolean notificationSent = false;
    
    @Column(updatable = false)
    private LocalDateTime createdAt;
    
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        if (calculatedAt == null) {
            calculatedAt = LocalDateTime.now();
        }
    }
}
