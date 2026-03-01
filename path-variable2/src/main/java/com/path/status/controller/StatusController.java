package com.path.status.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class StatusController {
	
	
    @RequestMapping("/viewStatus/{id}")
	public String display(@PathVariable ("id") int id) {
		System.out.println("StatusController.display() "+id);
		
		return "myPage";
	}

}
