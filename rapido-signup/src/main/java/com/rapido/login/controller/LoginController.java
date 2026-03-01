package com.rapido.login.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class LoginController {
	
	
	@RequestMapping("/viewSignup")
	public ModelAndView displayLoginPage() {
		
		
		System.out.println("LoginController.displayLoginPage()");
		
		ModelAndView mv=new ModelAndView();
		mv.setViewName("signup/signup");
		return mv;
	}

}
