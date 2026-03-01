package com.mamaearth.user.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.mamaearth.user.controller.request.LoginRequest;
import com.mamaearth.user.controller.request.UserIdRequest;
import com.mamaearth.user.service.UserService;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    // CREATE USER
    @PostMapping("/create")
    public ResponseEntity<String> createUser(
            @RequestBody UserIdRequest request) {

        String password = userService.createUser(request);
        return ResponseEntity.ok("Generated Password: " + password);
    }

    @GetMapping("/login")
    public ResponseEntity<String> login(
            @RequestParam("username") String username,
            @RequestParam("password") String password) {

        LoginRequest loginRequest = new LoginRequest();
        loginRequest.setUsername(username);
        loginRequest.setPassword(password);

        boolean success = userService.login(loginRequest);

        if (success) {
            return ResponseEntity.ok("Login successful");
        }
        return ResponseEntity.badRequest()
                .body("Invalid username or password");
    }

}
