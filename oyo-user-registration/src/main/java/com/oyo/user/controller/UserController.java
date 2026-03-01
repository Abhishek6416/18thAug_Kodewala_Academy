package com.oyo.user.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.oyo.user.controller.request.UserIdRequest;
import com.oyo.user.entity.UserEntity;
import com.oyo.user.service.UserService;

@RestController

@RequestMapping("/users")
public class UserController {
	
	@Autowired
	UserService userService;
	
	@PostMapping("/createUser")
	public String generateUser(@RequestBody UserIdRequest userIdRequest) {
		
		System.out.println("UserController.generateUser():::::Started--1---CONTROLLER LAYER");
		
		 String id=userService.createUser(userIdRequest);
		
		return "user id is generated successfully== "+id;
	}
	
	
	
	 // READ BY ID
    @GetMapping("/{id}")
    public UserEntity getUser(@PathVariable("id") String id) {
        return userService.getUserById(id);
    }

    // READ ALL
    @GetMapping("/all")
    public List<UserEntity> getAllUsers() {
        return userService.getAllUsers();
    }

    // UPDATE
    @PutMapping("/update/{id}")
    public String updateUser(@PathVariable("id") String id,
                             @RequestBody UserIdRequest request) {
        userService.updateUser(id, request);
        return "User updated successfully";
    }

    // DELETE
    @DeleteMapping("/delete/{id}")
    public String deleteUser(@PathVariable("id") String id) {
        userService.deleteUser(id);
        return "User deleted successfully";
    }

}
