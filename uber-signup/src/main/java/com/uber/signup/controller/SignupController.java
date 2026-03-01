package com.uber.signup.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class SignupController {
	
//	URL CAN BE ANYTHING LIKE VIEWSIGNUP AND ALL BUT THIS SHOULD MATCH THE INDEX.JSP WHERE THE FIRST PAGE WOULD GO
//	VIEWSIGNUP IS THE URL AND SIGNUP IS THE PAGE THAT NEEDED TO BE DISPLAYED IN THE UI
	
	
	@RequestMapping("/viewSignup")
	public ModelAndView displaySignupPage() {
		
		System.out.println("SignupController.displaySignupPage()");
		
		ModelAndView mv=new ModelAndView();
		mv.setViewName("signup");
		return mv;
	}
	
	
	@RequestMapping("/ubersignup")
	public ModelAndView doDisplay(@RequestParam("mobile")String mobile,@RequestParam("name")String name,@RequestParam("email")String email)
	
	{
		
		System.out.println("SignupController.doDisplay()");		
		
		
		System.out.println("Values after feeding is "+mobile+" "+email+" "+name);
		ModelAndView mv=new ModelAndView();
		mv.setViewName("configuration");
		return mv;
	}
	

}
