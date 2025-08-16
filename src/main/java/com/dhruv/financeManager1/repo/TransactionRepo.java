package com.dhruv.financeManager1.repo;


import com.dhruv.financeManager1.model.Category;
import com.dhruv.financeManager1.model.Transaction;
import com.dhruv.financeManager1.model.TransactionType;
import com.dhruv.financeManager1.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface TransactionRepo extends JpaRepository<Transaction, Long> {

    List<Transaction> findByUser(User user);

    List<Transaction> findByUserAndCategory(User user , Category category);

    List<Transaction> findByUserAndTransactionType(User user, TransactionType type);

    List<Transaction> findByUserAndDate(User user, LocalDate today);

    List<Transaction> findByUserAndDateBetween(User user, LocalDate from, LocalDate now);
}
