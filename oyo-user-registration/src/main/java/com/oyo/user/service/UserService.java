package com.oyo.user.service;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.oyo.user.controller.request.UserIdRequest;
import com.oyo.user.entity.UserEntity;
import com.oyo.user.repository.UserRepository;

@Service
public class UserService {

	
	@Autowired
	UserRepository userRepository;
	
	public String createUser(UserIdRequest userIdRequest) {
		
		System.out.println("UserService.createUser()::::::Service Layer Started");
		String fName=userIdRequest.getFname();
		String lName=userIdRequest.getLname();
		
		String email=userIdRequest.getEmail();
		
		System.out.println("UserService.createUser() "+fName+" "+lName+" "+email);
		
	
		// 1. Base from firstName + lastName (only letters)
		String base = (fName + lName)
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
		userEntity.setFname(fName);
		userEntity.setLname(lName);
		
		userRepository.saveUser(userEntity);
		System.out.println("UserService.createUser():::::Data Saved");
		
		return userId;
	}
	
	
	
	 // READ BY ID
    public UserEntity getUserById(String id) {
        return userRepository.getUserById(id);
    }

    // READ ALL
    public List<UserEntity> getAllUsers() {
        return userRepository.getAllUsers();
    }

    // UPDATE
    public void updateUser(String id, UserIdRequest request) {
        UserEntity user = userRepository.getUserById(id);
        if (user != null) {
            user.setFname(request.getFname());
            user.setLname(request.getLname());
            user.setEmail(request.getEmail());
            userRepository.updateUser(user);
        }
    }

    // DELETE
    public void deleteUser(String id) {
        userRepository.deleteUser(id);
    }
}
