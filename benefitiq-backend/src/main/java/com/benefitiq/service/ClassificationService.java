package com.benefitiq.service;

import com.benefitiq.dao.TransactionRepository;
import com.benefitiq.pojo.Transaction;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.Map;

/**
 * Service for classifying transactions and matching merchants to benefit categories
 */
@Service
@Slf4j
public class ClassificationService {
    
    @Autowired
    private TransactionRepository transactionRepository;
    
    // Merchant to Category mapping (simplified for demo)
    private static final Map<String, String> MERCHANT_CATEGORY_MAP = new HashMap<>();
    
    static {
        MERCHANT_CATEGORY_MAP.put("RESTAURANT", "DINING");
        MERCHANT_CATEGORY_MAP.put("AIRLINE", "TRAVEL");
        MERCHANT_CATEGORY_MAP.put("HOTEL", "TRAVEL");
        MERCHANT_CATEGORY_MAP.put("GAS_STATION", "FUEL");
        MERCHANT_CATEGORY_MAP.put("GROCERY", "GROCERIES");
        MERCHANT_CATEGORY_MAP.put("ENTERTAINMENT", "ENTERTAINMENT");
    }
    
    /**
     * Classify a transaction and determine its benefit category
     */
    @Transactional
    public Transaction classifyTransaction(Transaction transaction) {
        log.info("Classifying transaction: {}", transaction.getId());
        
        // Extract category from merchant name or use provided category
        String category = determineBenefitCategory(transaction.getMerchantName(), 
                                                   transaction.getMerchantCategory());
        
        transaction.setMerchantCategory(category);
        transaction.setStatus("CLASSIFIED");
        
        Transaction saved = transactionRepository.save(transaction);
        log.info("Transaction {} classified as: {}", saved.getId(), category);
        
        return saved;
    }
    
    /**
     * Determine benefit category from merchant information
     */
    private String determineBenefitCategory(String merchantName, String merchantCategory) {
        // Try to match from provided category first
        if (merchantCategory != null && !merchantCategory.isEmpty()) {
            String mapped = MERCHANT_CATEGORY_MAP.get(merchantCategory.toUpperCase());
            if (mapped != null) {
                return mapped;
            }
        }
        
        // Try to infer from merchant name
        if (merchantName != null) {
            String upperName = merchantName.toUpperCase();
            
            if (upperName.contains("RESTAURANT") || upperName.contains("CAFE") || 
                upperName.contains("DINING")) {
                return "DINING";
            } else if (upperName.contains("AIRLINE") || upperName.contains("HOTEL") || 
                       upperName.contains("TRAVEL")) {
                return "TRAVEL";
            } else if (upperName.contains("GAS") || upperName.contains("FUEL")) {
                return "FUEL";
            } else if (upperName.contains("GROCERY") || upperName.contains("MARKET")) {
                return "GROCERIES";
            }
        }
        
        return "OTHER";
    }
    
    /**
     * Batch classify multiple transactions
     */
    @Transactional
    public void classifyBatch(Iterable<Transaction> transactions) {
        transactions.forEach(this::classifyTransaction);
    }
}
