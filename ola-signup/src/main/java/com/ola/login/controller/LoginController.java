package com.ola.login.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class LoginController {
	
	
	@RequestMapping("/viewLogin")
	public ModelAndView displayLogin() {
		
		
		System.out.println("LoginController.displayLogin()");
		
		
		ModelAndView mv=new ModelAndView();
		mv.setViewName("displayPage");
		return mv;
		
	}
	
	
	
	@RequestMapping("viewDisplay")
	public ModelAndView doDisplay(@RequestParam ("name") String name,@RequestParam ("phone") String phone,@RequestParam ("email") String email) {
		
		System.out.println("LoginController.doDisplay()");
		
		
		ModelAndView mv=new ModelAndView();
		
		System.out.println("VALUES ARE "+name+" "+phone+" "+email);
		
		mv.setViewName("configuration");
		return mv;
	}

}
