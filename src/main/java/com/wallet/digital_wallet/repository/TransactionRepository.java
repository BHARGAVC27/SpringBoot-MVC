package com.wallet.digital_wallet.repository;

import com.wallet.digital_wallet.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> 
{
    List<Transaction> findByWalletId(String walletId);
    @Query("SELECT COALESCE(SUM(CASE " +
           "WHEN t.transactionType = 'Credit' THEN t.amount " +
           "WHEN t.transactionType = 'Debit' THEN -t.amount " +
           "ELSE 0 END), 0) " +
           "FROM Transaction t WHERE t.walletId = :walletId")
    Double getBalanceByWalletId(@Param("walletId") String walletId);
}