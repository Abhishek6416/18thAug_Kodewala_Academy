package com.amazon.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.amazon.entity.UserEntity;
import com.amazon.request.UserRequest;
import com.amazon.service.UserService;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    // POST API - CREATE USER
    @PostMapping("/create")
    public String createUser(@RequestBody UserRequest userRequest) {
        return userService.createUser(userRequest);
    }

    // GET API - PAGINATED DATA
    @GetMapping("/list")
    public List<UserEntity> getUsers(
            @RequestParam int page,
            @RequestParam int size) {

        return userService.getAllUsers(page, size);
    }
}
