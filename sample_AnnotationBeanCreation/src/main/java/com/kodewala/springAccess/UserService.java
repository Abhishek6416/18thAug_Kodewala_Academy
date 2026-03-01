package com.kodewala.springAccess;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

import com.kodewala.pojo.Driver;

@Component
public class UserService {

	
	@Autowired
	Driver driver;
	
	

	public void display() {
		
		System.out.println(driver.getfName());
		System.out.println(driver.getlName());
		
	}
}
