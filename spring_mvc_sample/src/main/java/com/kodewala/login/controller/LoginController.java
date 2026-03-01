package com.kodewala.login.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class LoginController {

	
	@RequestMapping("login")
	public String doLogin() {
		System.out.println("LoginController.doLogin()");
		
		return "";
	}
	
}
