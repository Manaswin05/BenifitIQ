package com.benefitiq.dao;

import com.benefitiq.pojo.GapScore;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface GapScoreRepository extends JpaRepository<GapScore, Long> {
    
    List<GapScore> findByCardMemberId(String cardMemberId);
    
    List<GapScore> findByCardMemberIdAndBenefitCategory(String cardMemberId, String benefitCategory);
    
    @Query("SELECT g FROM GapScore g WHERE g.cardMemberId = ?1 AND g.unclaimedValue >= ?2 " +
           "ORDER BY g.unclaimedValue DESC")
    List<GapScore> findHighValueGaps(String cardMemberId, BigDecimal threshold);
    
    @Query("SELECT g FROM GapScore g WHERE g.cardMemberId = ?1 AND g.notificationSent = false " +
           "AND g.unclaimedValue >= ?2")
    List<GapScore> findUnnotifiedGaps(String cardMemberId, BigDecimal threshold);
    
    @Query("SELECT g.benefitCategory, AVG(g.unclaimedValue), COUNT(g) FROM GapScore g " +
           "WHERE g.calculatedAt >= ?1 GROUP BY g.benefitCategory")
    List<Object[]> getCohortGapAnalytics(LocalDateTime since);
}
