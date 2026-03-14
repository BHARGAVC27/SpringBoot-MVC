package com.wallet.digital_wallet.service;

import com.wallet.digital_wallet.model.Transaction;
import com.wallet.digital_wallet.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TransactionService {

    @Autowired
    private TransactionRepository transactionRepository;

    public void saveTransaction(Transaction transaction) throws Exception {

        if (transaction.getAmount() == null || transaction.getAmount() <= 0) {
            throw new Exception("Amount must be a positive value.");
        }

        if ("Debit".equalsIgnoreCase(transaction.getTransactionType())) {

            Double currentBalance = transactionRepository
                                    .getBalanceByWalletId(transaction.getWalletId());

            if (currentBalance == null) currentBalance = 0.0;

            if (transaction.getAmount() > currentBalance) {
                throw new Exception(
                    "Insufficient balance! Current balance: "
                    + currentBalance
                    + ". Debit amount: "
                    + transaction.getAmount()
                );
            }
        }

        transactionRepository.save(transaction);
    }

    public List<Transaction> getAllTransactions() {
        return transactionRepository.findAll();
    }

    public List<Transaction> getTransactionsByWalletId(String walletId) {
        return transactionRepository.findByWalletId(walletId);
    }

    public Double getBalance(String walletId) {
        Double balance = transactionRepository.getBalanceByWalletId(walletId);
        return balance != null ? balance : 0.0;
    }
}