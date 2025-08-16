package com.dhruv.financeManager1.controller;

import com.dhruv.financeManager1.model.Transaction;
import com.dhruv.financeManager1.model.TransactionType;
import com.dhruv.financeManager1.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/transactions")
@CrossOrigin
public class TransactionController {

    @Autowired private TransactionService transactionService;

    @PostMapping("/{userEmail}/{categoryName}")
    public ResponseEntity<Transaction> addTransaction(
            @PathVariable String userEmail,
            @PathVariable String categoryName,
            @RequestBody Transaction transaction) {
        return ResponseEntity.ok(transactionService.addTransaction(userEmail, categoryName, transaction));
    }

    @GetMapping("/{userEmail}")
    public ResponseEntity<List<Transaction>> getAllTransactions(@PathVariable String userEmail) {
        return ResponseEntity.ok(transactionService.getUserTransactions(userEmail));
    }

    @GetMapping("/{userEmail}/category/{categoryName}")
    public ResponseEntity<List<Transaction>> getByCategory(
            @PathVariable String userEmail,
            @PathVariable String categoryName) {
        return ResponseEntity.ok(transactionService.getTransactionsByCategory(userEmail, categoryName));
    }

    @GetMapping("/{email}/type/{type}")
    public ResponseEntity<List<Transaction>> getByType(
            @PathVariable String email,
            @PathVariable TransactionType type) {
        return ResponseEntity.ok(transactionService.getTransactionsByType(email, type));
    }

    @GetMapping("/{email}/summary/today")
    public ResponseEntity<Map<String, Double>> getTodaySummary(@PathVariable String email) {
        return ResponseEntity.ok(transactionService.getTodaySummary(email));
    }


    @GetMapping("/{email}/summary/month")
    public ResponseEntity<Map<String, Double>> getMonthlySummary(@PathVariable String email) {
        return ResponseEntity.ok(transactionService.getMonthlySummary(email));
    }

    @GetMapping("/{email}/summary/category-wise")
    public ResponseEntity<Map<String, Double>> getCategoryWiseExpenses(@PathVariable String email) {
        return ResponseEntity.ok(transactionService.getCategoryWiseExpenses(email));
    }

    @GetMapping("/{email}/summary/monthly-expenses")
    public ResponseEntity<Map<String, Double>> getMonthlyExpenses(@PathVariable String email) {
        return ResponseEntity.ok(transactionService.getMonthlyExpenses(email));
    }

    @GetMapping("/{email}/summary/all")
    public ResponseEntity<Map<String, Double>> getAllTimeSummary(@PathVariable String email) {
        return ResponseEntity.ok(transactionService.getAllTimeSummary(email));
    }

    @GetMapping("/{email}/summary/daily-average")
    public ResponseEntity<Map<String, Double>> getDailyAvgExpense(
            @PathVariable String email,
            @RequestParam(defaultValue = "30") int days) {
        return ResponseEntity.ok(transactionService.getDailyAverageExpense(email, days));
    }
}
