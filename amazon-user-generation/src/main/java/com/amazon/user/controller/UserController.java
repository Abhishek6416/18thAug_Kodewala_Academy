package com.amazon.user.controller;

import java.util.UUID;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.amazon.user.controller.request.UserIdRequest;

@RestController
public class UserController {
	
	
	@GetMapping("generateUser")
	public String generateUserId(@RequestBody UserIdRequest userIdRequest) {
		
		System.out.println("UserController.generateUserId():::::STARTED");
		
		String firstName=userIdRequest.getFirstName();
		
		String lastName=userIdRequest.getLastName();
		
		String email=userIdRequest.getEmail();
		
		
		System.out.println("FirstName "+firstName);
		System.out.println("LAST NAME "+lastName);
		System.out.println("email "+email);
		
		// 1. Base from firstName + lastName (only letters)
		String base = (firstName + lastName)
		        .toLowerCase()
		        .replaceAll("[^a-z]", "");

		// 2. Random alphanumeric part
		String random = UUID.randomUUID()
		        .toString()
		        .replaceAll("-", "")
		        .substring(0, 8);

		// 3. Ensure base has minimum length
		if (base.length() < 4) {
		    base = String.format("%-4s", base).replace(' ', 'x');
		}

		// 4. Final userId (fixed length)
		String userId = (base.substring(0, 4) + random).substring(0, 12);
		
		System.out.println("RUNNING SUCCESSFULLY ");
		
		return "REQUEST RECEIVEED AND USER ID IS :"+userId;
		
	}

}
