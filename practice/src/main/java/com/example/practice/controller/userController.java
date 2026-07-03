package com.example.practice.controller;

import com.example.practice.User;
import com.example.practice.service.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class userController {

    @Autowired
    private UserService service;

    @PostMapping
    public User addUser(@RequestBody User user){
        return service.saveUser(user);
    }

    @GetMapping
    public List<User> getAll(){
        return service.getUsers();
    }
}