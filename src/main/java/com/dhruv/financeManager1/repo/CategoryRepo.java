package com.dhruv.financeManager1.repo;

import com.dhruv.financeManager1.model.Category;
import com.dhruv.financeManager1.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CategoryRepo extends JpaRepository<Category, Integer> {

    List<Category> findByUserEmail(String UserEmail);


    Optional<Category> findByNameAndUser(String categoryName, User user);
}
