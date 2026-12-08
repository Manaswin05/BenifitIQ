package com.benefitiq.dao;

import com.benefitiq.pojo.Benefit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface BenefitRepository extends JpaRepository<Benefit, Long> {
    
    List<Benefit> findByCardMemberId(String cardMemberId);
    
    List<Benefit> findByCardMemberIdAndIsActive(String cardMemberId, Boolean isActive);
    
    List<Benefit> findByCardMemberIdAndBenefitType(String cardMemberId, String benefitType);
    
    @Query("SELECT b FROM Benefit b WHERE b.cardMemberId = ?1 AND b.expiryDate <= ?2 AND b.isActive = true")
    List<Benefit> findExpiringBenefits(String cardMemberId, LocalDate expiryDate);
    
    @Query("SELECT b FROM Benefit b WHERE b.cardMemberId = ?1 AND " +
           "(b.entitlementValue - b.redeemedValue) > 0 AND b.isActive = true")
    List<Benefit> findUnredeemedBenefits(String cardMemberId);
}
