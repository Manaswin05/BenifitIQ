package com.benefitiq.service;

import com.benefitiq.dao.BenefitRepository;
import com.benefitiq.dao.GapScoreRepository;
import com.benefitiq.dao.TransactionRepository;
import com.benefitiq.pojo.Benefit;
import com.benefitiq.pojo.GapScore;
import com.benefitiq.pojo.Transaction;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;

/**
 * Service for analyzing benefit gaps and calculating unclaimed value
 */
@Service
@Slf4j
public class GapAnalysisService {
    
    @Autowired
    private TransactionRepository transactionRepository;
    
    @Autowired
    private BenefitRepository benefitRepository;
    
    @Autowired
    private GapScoreRepository gapScoreRepository;
    
    /**
     * Analyze a transaction and calculate potential benefit gap
     */
    @Transactional
    public GapScore analyzeTransaction(Transaction transaction) {
        log.info("Analyzing gap for transaction: {}", transaction.getId());
        
        // Find matching benefits for this transaction category
        List<Benefit> matchingBenefits = benefitRepository.findByCardMemberIdAndBenefitType(
            transaction.getCardMemberId(),
            transaction.getMerchantCategory()
        );
        
        if (matchingBenefits.isEmpty()) {
            log.debug("No matching benefits found for category: {}", transaction.getMerchantCategory());
            return null;
        }
        
        // Calculate scores
        double spendRecencyScore = calculateSpendRecencyScore(transaction.getCardMemberId(), 
                                                              transaction.getMerchantCategory());
        double categoryFrequencyScore = calculateCategoryFrequencyScore(transaction.getCardMemberId(), 
                                                                       transaction.getMerchantCategory());
        double redemptionHistoryScore = calculateRedemptionHistoryScore(transaction.getCardMemberId());
        
        // Calculate probability score (weighted average)
        double probabilityScore = (spendRecencyScore * 0.4 + 
                                  categoryFrequencyScore * 0.4 + 
                                  redemptionHistoryScore * 0.2) / 100.0;
        
        // Find the benefit with highest remaining value
        Benefit primaryBenefit = matchingBenefits.stream()
            .filter(b -> b.getRemainingValue().compareTo(BigDecimal.ZERO) > 0)
            .max((b1, b2) -> b1.getRemainingValue().compareTo(b2.getRemainingValue()))
            .orElse(null);
        
        if (primaryBenefit == null) {
            log.debug("All matching benefits fully redeemed");
            return null;
        }
        
        // Calculate unclaimed value: Probability × Remaining Benefit Value
        BigDecimal unclaimedValue = primaryBenefit.getRemainingValue()
            .multiply(BigDecimal.valueOf(probabilityScore))
            .setScale(2, RoundingMode.HALF_UP);
        
        // Create gap score
        GapScore gapScore = new GapScore();
        gapScore.setCardMemberId(transaction.getCardMemberId());
        gapScore.setBenefitCategory(transaction.getMerchantCategory());
        gapScore.setUnclaimedValue(unclaimedValue);
        gapScore.setProbabilityScore(probabilityScore);
        gapScore.setSpendRecencyScore(spendRecencyScore);
        gapScore.setCategoryFrequencyScore(categoryFrequencyScore);
        gapScore.setRedemptionHistoryScore(redemptionHistoryScore);
        gapScore.setTransactionId(transaction.getId());
        gapScore.setBenefitId(primaryBenefit.getId());
        gapScore.setCalculatedAt(LocalDateTime.now());
        
        String recommendation = generateRecommendation(primaryBenefit, unclaimedValue);
        gapScore.setRecommendation(recommendation);
        
        GapScore saved = gapScoreRepository.save(gapScore);
        log.info("Gap score calculated: ${} unclaimed for category {}", 
                 unclaimedValue, transaction.getMerchantCategory());
        
        return saved;
    }
    
    /**
     * Calculate spend recency score (0-100)
     * Higher score = more recent spending in this category
     */
    private double calculateSpendRecencyScore(String cardMemberId, String category) {
        LocalDateTime thirtyDaysAgo = LocalDateTime.now().minus(30, ChronoUnit.DAYS);
        List<Transaction> recentTransactions = transactionRepository.findRecentTransactions(
            cardMemberId, thirtyDaysAgo
        );
        
        long categoryCount = recentTransactions.stream()
            .filter(t -> category.equals(t.getMerchantCategory()))
            .count();
        
        // Simple scoring: more transactions = higher score
        return Math.min(100.0, categoryCount * 10.0);
    }
    
    /**
     * Calculate category frequency score (0-100)
     * Higher score = user frequently spends in this category
     */
    private double calculateCategoryFrequencyScore(String cardMemberId, String category) {
        List<Transaction> categoryTransactions = transactionRepository
            .findByCardMemberIdAndMerchantCategory(cardMemberId, category);
        
        List<Transaction> allTransactions = transactionRepository.findByCardMemberId(cardMemberId);
        
        if (allTransactions.isEmpty()) {
            return 0.0;
        }
        
        // Calculate frequency as percentage of total transactions
        double frequency = (categoryTransactions.size() * 100.0) / allTransactions.size();
        return Math.min(100.0, frequency);
    }
    
    /**
     * Calculate redemption history score (0-100)
     * Higher score = user has good history of redeeming benefits
     */
    private double calculateRedemptionHistoryScore(String cardMemberId) {
        List<Benefit> allBenefits = benefitRepository.findByCardMemberId(cardMemberId);
        
        if (allBenefits.isEmpty()) {
            return 50.0; // Neutral score for new users
        }
        
        long redeemedCount = allBenefits.stream()
            .filter(b -> b.getRedeemedValue().compareTo(BigDecimal.ZERO) > 0)
            .count();
        
        double redemptionRate = (redeemedCount * 100.0) / allBenefits.size();
        return redemptionRate;
    }
    
    /**
     * Generate a personalized recommendation message
     */
    private String generateRecommendation(Benefit benefit, BigDecimal unclaimedValue) {
        long daysUntilExpiry = benefit.getDaysUntilExpiry();
        
        StringBuilder recommendation = new StringBuilder();
        recommendation.append("You have $")
                     .append(unclaimedValue)
                     .append(" in unclaimed ")
                     .append(benefit.getBenefitType())
                     .append(" benefits. ");
        
        if (daysUntilExpiry <= 30) {
            recommendation.append("Expires in ")
                         .append(daysUntilExpiry)
                         .append(" days! ");
        }
        
        recommendation.append("Use it before it expires on ")
                     .append(benefit.getExpiryDate())
                     .append(".");
        
        return recommendation.toString();
    }
}
