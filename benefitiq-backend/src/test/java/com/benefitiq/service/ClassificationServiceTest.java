package com.benefitiq.service;

import com.benefitiq.dao.TransactionRepository;
import com.benefitiq.pojo.Transaction;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ClassificationServiceTest {
    
    @Mock
    private TransactionRepository transactionRepository;
    
    @InjectMocks
    private ClassificationService classificationService;
    
    private Transaction testTransaction;
    
    @BeforeEach
    void setUp() {
        testTransaction = new Transaction();
        testTransaction.setId(1L);
        testTransaction.setCardMemberId("TEST_MEMBER");
        testTransaction.setMerchantName("Joe's Restaurant");
        testTransaction.setMerchantCategory("RESTAURANT");
        testTransaction.setAmount(new BigDecimal("125.50"));
        testTransaction.setTransactionDate(LocalDateTime.now());
        testTransaction.setStatus("PENDING");
    }
    
    @Test
    void testClassifyTransaction_RestaurantCategory() {
        // Arrange
        when(transactionRepository.save(any(Transaction.class))).thenReturn(testTransaction);
        
        // Act
        Transaction result = classificationService.classifyTransaction(testTransaction);
        
        // Assert
        assertNotNull(result);
        assertEquals("DINING", result.getMerchantCategory());
        assertEquals("CLASSIFIED", result.getStatus());
        verify(transactionRepository, times(1)).save(any(Transaction.class));
    }
    
    @Test
    void testClassifyTransaction_AirlineCategory() {
        // Arrange
        testTransaction.setMerchantName("Delta Airlines");
        testTransaction.setMerchantCategory("AIRLINE");
        when(transactionRepository.save(any(Transaction.class))).thenReturn(testTransaction);
        
        // Act
        Transaction result = classificationService.classifyTransaction(testTransaction);
        
        // Assert
        assertNotNull(result);
        assertEquals("TRAVEL", result.getMerchantCategory());
        assertEquals("CLASSIFIED", result.getStatus());
    }
    
    @Test
    void testClassifyTransaction_InferFromMerchantName() {
        // Arrange
        testTransaction.setMerchantName("CAFE MOCHA");
        testTransaction.setMerchantCategory("OTHER");
        when(transactionRepository.save(any(Transaction.class))).thenReturn(testTransaction);
        
        // Act
        Transaction result = classificationService.classifyTransaction(testTransaction);
        
        // Assert
        assertNotNull(result);
        assertEquals("DINING", result.getMerchantCategory());
    }
}
