package com.benefitiq.controller;

import com.benefitiq.dao.TransactionRepository;
import com.benefitiq.pojo.GapScore;
import com.benefitiq.pojo.Transaction;
import com.benefitiq.service.ClassificationService;
import com.benefitiq.service.GapAnalysisService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * REST Controller for Transaction operations
 */
@RestController
@RequestMapping("/api/transactions")
@CrossOrigin(origins = "*")
@Slf4j
public class TransactionController {
    
    @Autowired
    private TransactionRepository transactionRepository;
    
    @Autowired
    private ClassificationService classificationService;
    
    @Autowired
    private GapAnalysisService gapAnalysisService;
    
    /**
     * Ingest a new transaction from the frontend
     */
    @PostMapping("/ingest")
    public ResponseEntity<Map<String, Object>> ingestTransaction(@RequestBody Transaction transaction) {
        log.info("Ingesting transaction for member: {}", transaction.getCardMemberId());
        
        try {
            // Step 1: Save the transaction
            Transaction saved = transactionRepository.save(transaction);
            
            // Step 2: Classify the transaction
            Transaction classified = classificationService.classifyTransaction(saved);
            
            // Step 3: Analyze for benefit gap
            GapScore gapScore = gapAnalysisService.analyzeTransaction(classified);
            
            // Step 4: Prepare response
            Map<String, Object> response = new HashMap<>();
            response.put("transaction", classified);
            response.put("gapScore", gapScore);
            response.put("status", "SUCCESS");
            
            if (gapScore != null) {
                response.put("message", "Transaction processed. Potential gap detected: $" + 
                           gapScore.getUnclaimedValue());
            } else {
                response.put("message", "Transaction processed. No significant gap detected.");
            }
            
            return ResponseEntity.ok(response);
            
        } catch (Exception e) {
            log.error("Error ingesting transaction", e);
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("status", "ERROR");
            errorResponse.put("message", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }
    
    /**
     * Get all transactions for a card member
     */
    @GetMapping("/member/{cardMemberId}")
    public ResponseEntity<List<Transaction>> getTransactionsByMember(@PathVariable String cardMemberId) {
        List<Transaction> transactions = transactionRepository.findByCardMemberId(cardMemberId);
        return ResponseEntity.ok(transactions);
    }
    
    /**
     * Get transaction by ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<Transaction> getTransactionById(@PathVariable Long id) {
        return transactionRepository.findById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }
    
    /**
     * Get all transactions
     */
    @GetMapping
    public ResponseEntity<List<Transaction>> getAllTransactions() {
        List<Transaction> transactions = transactionRepository.findAll();
        return ResponseEntity.ok(transactions);
    }
}
