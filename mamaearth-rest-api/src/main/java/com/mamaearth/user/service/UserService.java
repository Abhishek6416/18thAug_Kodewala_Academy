package com.mamaearth.user.service;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mamaearth.user.controller.request.LoginRequest;
import com.mamaearth.user.controller.request.UserIdRequest;
import com.mamaearth.user.entity.UserEntity;
import com.mamaearth.user.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    // CREATE USER
    public String createUser(UserIdRequest request) {

        String generatedPassword = UUID.randomUUID()
                .toString()
                .substring(0, 8);

        UserEntity user = new UserEntity();
        user.setId(UUID.randomUUID().toString());
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(generatedPassword);

        userRepository.saveUser(user);

        return generatedPassword;
    }

    // LOGIN
    public boolean login(LoginRequest loginRequest) {

        UserEntity user = userRepository.findByUsername(
                loginRequest.getUsername());

        if (user == null) {
            return false;
        }

        return user.getPassword()
                .equals(loginRequest.getPassword());
    }
}
