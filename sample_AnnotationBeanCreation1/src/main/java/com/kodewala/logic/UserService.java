package com.kodewala.logic;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.kodewala.pojo.User;

@Component
public class UserService {
	
	@Autowired
	User user;
	
	
	public void displayName() {
		System.out.println("Name is "+user.getName());
		
		System.out.println("Age is "+user.getAge());
	}

}
