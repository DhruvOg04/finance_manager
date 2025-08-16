package com.dhruv.financeManager1.service;

import com.dhruv.financeManager1.model.User;
import com.dhruv.financeManager1.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepo userRepo ;

    public User registerUser(User user){

        return userRepo.save(user);
    }

    public User loginUser(String email , String password){

        return userRepo.findByEmail(email).filter(user -> user.getPassword().equals(password)).orElse(null);
    }

}
