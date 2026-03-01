package com.pathvariable.status.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class StatusController {
	
	
	
	@RequestMapping("/showStatus/{id}")
	public String status(@PathVariable("id") int id) {
		
		System.out.println("StatusController.status()");
		
		System.out.println("StatusController.status()....."+id);
		return "statusPage";
	}

}
