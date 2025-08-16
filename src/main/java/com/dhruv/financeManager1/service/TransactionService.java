package com.dhruv.financeManager1.service;

import com.dhruv.financeManager1.model.*;
import com.dhruv.financeManager1.repo.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

@Service
public class TransactionService {

    @Autowired private TransactionRepo transactionRepo;
    @Autowired private UserRepo userRepo;
    @Autowired private CategoryRepo categoryRepo;

    public Transaction addTransaction(String userEmail, String categoryName, Transaction transaction) {
        User user = userRepo.findByEmail(userEmail).orElseThrow(() -> new RuntimeException("User not found"));

        Category category = categoryRepo.findByNameAndUser(categoryName, user)
                .orElseGet(() -> {
                    Category newCategory = new Category();
                    newCategory.setName(categoryName);
                    newCategory.setUser(user);
                    return categoryRepo.save(newCategory);
                });

        transaction.setUser(user);
        transaction.setCategory(category);
        if (transaction.getDate() == null) {
            transaction.setDate(LocalDate.now());
        }
        return transactionRepo.save(transaction);
    }

    public List<Transaction> getUserTransactions(String userEmail) {
        User user = userRepo.findByEmail(userEmail).orElseThrow(() -> new RuntimeException("User not found"));
        return transactionRepo.findByUser(user);
    }

    public List<Transaction> getTransactionsByCategory(String userEmail, String categoryName) {
        User user = userRepo.findByEmail(userEmail).orElseThrow(() -> new RuntimeException("User not found"));
        Category category = categoryRepo.findByNameAndUser(categoryName, user)
                .orElseThrow(() -> new RuntimeException("Category not found"));
        return transactionRepo.findByUserAndCategory(user, category);
    }

    public List<Transaction> getTransactionsByType(String userEmail, TransactionType type) {
        User user = userRepo.findByEmail(userEmail)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return transactionRepo.findByUserAndTransactionType(user, type);
    }

    public Map<String, Double> getTodaySummary(String email) {
        User user = userRepo.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));
        LocalDate today = LocalDate.now();

        List<Transaction> todayTransactions = transactionRepo.findByUserAndDate(user, today);

        double income = 0, expense = 0;
        for (Transaction t : todayTransactions) {
            if (t.getTransactionType() == TransactionType.INCOME) {
                income += t.getAmount();
            } else {
                expense += t.getAmount();
            }
        }

        Map<String, Double> summary = new HashMap<>();
        summary.put("todayIncome", income);
        summary.put("todayExpense", expense);
        summary.put("todayBalance", income - expense);
        return summary;
    }
    public Map<String, Double> getCategoryWiseExpenses(String email) {
        User user = getUserByEmail(email);
        List<Transaction> transactions = transactionRepo.findByUserAndTransactionType(user, TransactionType.EXPENSE);

        Map<String, Double> categoryMap = new HashMap<>();
        for (Transaction t : transactions) {
            String category = t.getCategory().getName();
            categoryMap.put(category, categoryMap.getOrDefault(category, 0.0) + t.getAmount());
        }

        return categoryMap;
    }
    public Map<String, Double> getMonthlyExpenses(String email) {
        User user = getUserByEmail(email);
        List<Transaction> transactions = transactionRepo.findByUserAndTransactionType(user, TransactionType.EXPENSE);

        Map<String, Double> monthlyMap = new TreeMap<>(); // to keep months sorted

        for (Transaction t : transactions) {
            String month = t.getDate().getMonth().toString().substring(0, 3); // e.g., JAN
            monthlyMap.put(month, monthlyMap.getOrDefault(month, 0.0) + t.getAmount());
        }

        return monthlyMap;
    }

    public Map<String, Double> getMonthlySummary(String email) {
        User user = getUserByEmail(email);
        LocalDate now = LocalDate.now();
        LocalDate firstOfMonth = now.withDayOfMonth(1);
        List<Transaction> monthTxns = transactionRepo.findByUserAndDateBetween(user, firstOfMonth, now);
        return calculateSummary(monthTxns);
    }

    // 🔹 3. All-time Summary
    public Map<String, Double> getAllTimeSummary(String email) {
        User user = getUserByEmail(email);
        List<Transaction> allTxns = transactionRepo.findByUser(user);
        return calculateSummary(allTxns);
    }

    // 🔹 4. Daily Average Expense (Last N Days)
    public Map<String, Double> getDailyAverageExpense(String email, int days) {
        User user = getUserByEmail(email);
        LocalDate now = LocalDate.now();
        LocalDate from = now.minusDays(days);
        List<Transaction> txns = transactionRepo.findByUserAndDateBetween(user, from, now);

        double totalExpense = txns.stream()
                .filter(t -> t.getTransactionType() == TransactionType.EXPENSE)
                .mapToDouble(Transaction::getAmount)
                .sum();

        double average = totalExpense / days;

        Map<String, Double> result = new HashMap<>();
        result.put("averageDailyExpense", average);
        result.put("totalExpense", totalExpense);
        result.put("daysCounted", (double) days);
        return result;
    }

    // Helper Methods
    private Map<String, Double> calculateSummary(List<Transaction> transactions) {
        double income = 0.0, expense = 0.0;
        for (Transaction t : transactions) {
            if (t.getTransactionType() == TransactionType.INCOME) {
                income += t.getAmount();
            } else {
                expense += t.getAmount();
            }
        }

        Map<String, Double> summary = new HashMap<>();
        summary.put("income", income);
        summary.put("expense", expense);
        summary.put("balance", income - expense);
        return summary;
    }

    private User getUserByEmail(String email) {
        return userRepo.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));
    }
}


