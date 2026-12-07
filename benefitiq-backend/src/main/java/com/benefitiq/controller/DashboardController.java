package com.benefitiq.controller;

import com.benefitiq.dao.BenefitRepository;
import com.benefitiq.dao.GapScoreRepository;
import com.benefitiq.dao.TransactionRepository;
import com.benefitiq.pojo.Benefit;
import com.benefitiq.pojo.GapScore;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * REST Controller for Dashboard analytics and observability
 */
@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin(origins = "*")
@Slf4j
public class DashboardController {
    
    @Autowired
    private GapScoreRepository gapScoreRepository;
    
    @Autowired
    private BenefitRepository benefitRepository;
    
    @Autowired
    private TransactionRepository transactionRepository;
    
    /**
     * Get gap analytics for a specific card member
     */
    @GetMapping("/member/{cardMemberId}/gaps")
    public ResponseEntity<Map<String, Object>> getMemberGapAnalytics(@PathVariable String cardMemberId) {
        List<GapScore> gapScores = gapScoreRepository.findByCardMemberId(cardMemberId);
        
        // Calculate total unclaimed value
        BigDecimal totalUnclaimed = gapScores.stream()
            .map(GapScore::getUnclaimedValue)
            .reduce(BigDecimal.ZERO, BigDecimal::add);
        
        // Group by category
        Map<String, BigDecimal> categoryGaps = gapScores.stream()
            .collect(Collectors.groupingBy(
                GapScore::getBenefitCategory,
                Collectors.reducing(BigDecimal.ZERO, GapScore::getUnclaimedValue, BigDecimal::add)
            ));
        
        Map<String, Object> response = new HashMap<>();
        response.put("totalUnclaimedValue", totalUnclaimed);
        response.put("categoryGaps", categoryGaps);
        response.put("gapScores", gapScores);
        response.put("totalGaps", gapScores.size());
        
        return ResponseEntity.ok(response);
    }
    
    /**
     * Get cohort-level gap analytics
     */
    @GetMapping("/cohort/gaps")
    public ResponseEntity<Map<String, Object>> getCohortGapAnalytics(
            @RequestParam(defaultValue = "30") int days) {
        
        LocalDateTime since = LocalDateTime.now().minusDays(days);
        List<Object[]> cohortData = gapScoreRepository.getCohortGapAnalytics(since);
        
        List<Map<String, Object>> analytics = cohortData.stream()
            .map(row -> {
                Map<String, Object> item = new HashMap<>();
                item.put("category", row[0]);
                item.put("averageGap", row[1]);
                item.put("count", row[2]);
                return item;
            })
            .collect(Collectors.toList());
        
        Map<String, Object> response = new HashMap<>();
        response.put("period", days + " days");
        response.put("analytics", analytics);
        
        return ResponseEntity.ok(response);
    }
    
    /**
     * Get expiring benefits for a card member
     */
    @GetMapping("/member/{cardMemberId}/expiring-benefits")
    public ResponseEntity<List<Benefit>> getExpiringBenefits(
            @PathVariable String cardMemberId,
            @RequestParam(defaultValue = "30") int daysAhead) {
        
        LocalDate expiryDate = LocalDate.now().plusDays(daysAhead);
        List<Benefit> expiringBenefits = benefitRepository.findExpiringBenefits(cardMemberId, expiryDate);
        
        return ResponseEntity.ok(expiringBenefits);
    }
    
    /**
     * Get spending summary by category
     */
    @GetMapping("/member/{cardMemberId}/spending-summary")
    public ResponseEntity<List<Map<String, Object>>> getSpendingSummary(@PathVariable String cardMemberId) {
        List<Object[]> summaryData = transactionRepository.getCategorySpendingSummary(cardMemberId);
        
        List<Map<String, Object>> summary = summaryData.stream()
            .map(row -> {
                Map<String, Object> item = new HashMap<>();
                item.put("category", row[0]);
                item.put("transactionCount", row[1]);
                item.put("totalAmount", row[2]);
                return item;
            })
            .collect(Collectors.toList());
        
        return ResponseEntity.ok(summary);
    }
    
    /**
     * Get high-value gaps that need notification
     */
    @GetMapping("/member/{cardMemberId}/high-value-gaps")
    public ResponseEntity<List<GapScore>> getHighValueGaps(
            @PathVariable String cardMemberId,
            @RequestParam(defaultValue = "50.0") BigDecimal threshold) {
        
        List<GapScore> highValueGaps = gapScoreRepository.findHighValueGaps(cardMemberId, threshold);
        return ResponseEntity.ok(highValueGaps);
    }
}
