package com.kodewala.login.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class LoginController {

    @GetMapping("login")
    public ModelAndView doLogin() {
        System.out.println("LoginController.doLogin()");
        
        return new ModelAndView("login"); 
        
    }
}
