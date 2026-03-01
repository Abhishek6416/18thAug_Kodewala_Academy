package com.kodewala.springconfig;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

import com.kodewala.pojo.Account;

@Configuration
@ComponentScan("com.kodewala")
public class SpringConfig {
	
	
	
	
	@Bean("user1")
	public Account doAcc() {
		
		System.out.println("SpringConfig.doAcc()..............user1");
		return new Account();
	}

	@Bean("user2")
	@Primary
	public Account createAcc() {
		
		System.out.println("SpringConfig.createAcc()..............user2");
		return new Account();
	}
}
