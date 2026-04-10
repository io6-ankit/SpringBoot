package com.example.second.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.second.model.User;

@RestController
public class UserController {

    @PostMapping("/addUser")
    public String addUser(@RequestBody User user) {

        return "User Added: " + user.getName() + " , Age: " + user.getAge();
    }
}
