package com.kodewala.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import com.kodewala.pojo.Account;

@Component

public class AccManagement {
	
	@Autowired
	@Qualifier("user1")
	Account acc;
	
	public void doDisplay() {
		
		System.out.println("AccManagement.doDisplay().............");
	}

}
