package com.flipkart.user.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.flipkart.user.controller.request.UserIdRequest;
import com.flipkart.user.service.UserService;

@RestController
@RequestMapping("/users")
public class UserController {

@Autowired	
UserService userService;	
	
	@PostMapping("/generateUser")
	public String genarateUser(@RequestBody UserIdRequest userIdRequest) {
		
		System.out.println("UserController.genarateUser()::::request Recieved");
		
		
		
		String userId=userService.generateUserId(userIdRequest);
		
		
		return "User created successfully. UserId = " + userId;
		
		
	}

}
