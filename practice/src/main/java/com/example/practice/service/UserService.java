package com.example.practice.service;

import com.example.practice.Repository.UserRepository;
import com.example.practice.User;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository repo;

    public User saveUser(User user){
        return repo.save(user);
    }

    public List<User> getUsers(){
        return repo.findAll();
    }
}