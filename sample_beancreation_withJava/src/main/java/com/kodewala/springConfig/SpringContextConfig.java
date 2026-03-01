package com.kodewala.springConfig;

import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

import com.kodewala.pojo.DriverUser;

@Component
public class SpringContextConfig {
	
	
	
	@Bean("user1")
	public DriverUser doDisplay() {
		
		
		
		DriverUser user=new DriverUser();
		
		user.setFirstName("YO YO");
		user.setLastName("HoneySingh");
		return user;
		
	}
	
	
	@Bean("user2")
	public DriverUser doDisplay2() {
		
		
		
		DriverUser user=new DriverUser();
		
		user.setFirstName("Abk");
		user.setLastName("Singh");
		return user;
		
	}
	
	
	
	

}
