package com.mendes15.api.api.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.mendes15.api.api.model.User;
import com.mendes15.api.api.service.UserService;

@RestController
public class UserController {
    UserService userService;
    
    @Autowired
    UserController(UserService userService){
        this.userService = userService;
    }

    @GetMapping
    public List<User> users() {
        return userService.createUserList();
    }

    @GetMapping("/user")
    public User getUserById(@RequestParam Integer id) {
        return userService.getUserById(id);
    }
}
