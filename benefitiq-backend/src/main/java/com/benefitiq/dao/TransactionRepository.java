package com.benefitiq.dao;

import com.benefitiq.pojo.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    
    List<Transaction> findByCardMemberId(String cardMemberId);
    
    List<Transaction> findByCardMemberIdAndStatus(String cardMemberId, String status);
    
    List<Transaction> findByCardMemberIdAndMerchantCategory(String cardMemberId, String merchantCategory);
    
    @Query("SELECT t FROM Transaction t WHERE t.cardMemberId = ?1 AND t.transactionDate >= ?2")
    List<Transaction> findRecentTransactions(String cardMemberId, LocalDateTime since);
    
    @Query("SELECT t.merchantCategory, COUNT(t), SUM(t.amount) FROM Transaction t " +
           "WHERE t.cardMemberId = ?1 GROUP BY t.merchantCategory")
    List<Object[]> getCategorySpendingSummary(String cardMemberId);
}
