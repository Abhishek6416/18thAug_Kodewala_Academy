package com.flipkart.user.service;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

import com.flipkart.user.controller.request.UserIdRequest;
import com.flipkart.user.entity.UserEntity;
import com.flipkart.user.repository.UserRepository;

@Service
public class UserService {
	
	@Autowired
	UserRepository userRepository;
	
	public String generateUserId( UserIdRequest userIdRequest) {
		
		
		System.out.println("UserService.generateUserId()::::::STARTED");
		String firstName=userIdRequest.getFirstName();
		
		String lastName=userIdRequest.getLastName();
		
		String email=userIdRequest.getEmail();
		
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
				
			
				
				UserEntity userEntity=new UserEntity();
				userEntity.setId(userId);
		   userEntity.setEmail(email);
		   userEntity.setFirstName(firstName);
		   userEntity.setLastName(lastName);
		   
		   
		   userRepository.saveUser(userEntity);
		   
			System.out.println("RUNNING SUCCESSFULLY::::::::::saved ");
			
				
				return userId;
				
	}
	

}
