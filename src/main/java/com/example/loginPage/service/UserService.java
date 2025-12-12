package com.example.loginPage.service;

import com.example.loginPage.model.User;
import com.example.loginPage.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    UserRepo repo;

    public void addUser(User user){
        repo.save(user);
    }

    public User findByMail(String email){
        return repo.findByEmail(email);
    }

    public boolean emailExists(String email) {
        return repo.findByEmail(email) != null;
    }

}
