package com.zaalima.login.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class LoginController {
	
	
	
	@RequestMapping("/viewSignup")
	public ModelAndView displayLoginSignup() {
		
		System.out.println("LoginController.displayLoginSignup()");
		
		ModelAndView mv=new ModelAndView();
		
		mv.setViewName("signup");
		return mv;
	}

}