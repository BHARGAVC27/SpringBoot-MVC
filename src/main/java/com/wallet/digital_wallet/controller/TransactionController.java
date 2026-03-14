package com.wallet.digital_wallet.controller;

import com.wallet.digital_wallet.model.Transaction;
import com.wallet.digital_wallet.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.util.List;

@Controller
public class TransactionController {

    @Autowired
    private TransactionService transactionService;

    // GET / → Show home page
    @GetMapping("/")
    public String homePage(Model model) {

        // Create empty transaction object for the form
        Transaction transaction = new Transaction();

        // Fetch all transactions from DB to show in table
        List<Transaction> transactions = transactionService.getAllTransactions();

        // Pass both to the HTML page
        model.addAttribute("transaction", transaction);
        model.addAttribute("transactions", transactions);

        return "index"; // looks for templates/index.html
    }

    // POST /save → Save new transaction
    @PostMapping("/save")
    public String saveTransaction(
            @ModelAttribute("transaction") Transaction transaction,
            RedirectAttributes redirectAttributes) {

        // Basic field validation
        if (transaction.getUserName() == null || 
            transaction.getUserName().isBlank()) {
            redirectAttributes.addFlashAttribute(
                "errorMessage", "User Name is required.");
            return "redirect:/";
        }

        if (transaction.getWalletId() == null || 
            transaction.getWalletId().isBlank()) {
            redirectAttributes.addFlashAttribute(
                "errorMessage", "Wallet ID is required.");
            return "redirect:/";
        }

        if (transaction.getTransactionType() == null || 
            transaction.getTransactionType().isBlank()) {
            redirectAttributes.addFlashAttribute(
                "errorMessage", "Transaction Type is required.");
            return "redirect:/";
        }

        if (transaction.getAmount() == null) {
            redirectAttributes.addFlashAttribute(
                "errorMessage", "Amount is required.");
            return "redirect:/";
        }

        // Try saving — catch any business rule errors from Service
        try {
            transactionService.saveTransaction(transaction);
            redirectAttributes.addFlashAttribute(
                "successMessage", "Transaction saved successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute(
                "errorMessage", e.getMessage());
        }

        return "redirect:/";
    }
}