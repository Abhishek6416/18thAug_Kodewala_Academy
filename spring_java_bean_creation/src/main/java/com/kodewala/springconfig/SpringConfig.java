package com.kodewala.springconfig;

import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

import com.kodewala.pojo.User;

@Component   //taking responsibility for bean creation
public class SpringConfig {
	
	@Bean("user1")
	public User doDisplay() {
		
		
		User user=new User();
		user.setUserName("ABK34561423");
		user.setLastName("Abk--1");
		return user;
	}

}
