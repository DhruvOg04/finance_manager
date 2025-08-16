package com.dhruv.financeManager1.service;

import com.dhruv.financeManager1.model.Category;
import com.dhruv.financeManager1.model.User;
import com.dhruv.financeManager1.repo.CategoryRepo;
import com.dhruv.financeManager1.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategoryService {
    @Autowired
    private CategoryRepo categoryRepo;
    @Autowired
    private UserRepo userRepo;

    public List<Category> getUserCategories(String userEmail){

        return categoryRepo.findByUserEmail(userEmail);
    }
    public Category addCategory(Category category){

        return categoryRepo.save(category);
    }
}