package com.amazon.profile.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.amazon.profile.request.ProfileRequest;
import com.amazon.profile.service.ProfileService;

@Controller
public class ProfileController {
	
	@Autowired
	ProfileService profileService;
	
	@GetMapping("viewProfile")
	public String viewPage() {
		
		
		System.out.println("ProfileController.viewPage()::::::");
		return "viewPage";
	}
	
	
	@PostMapping("createProfile")
	public String doDisplay(@ModelAttribute ProfileRequest profileRequest) {
		
		
		System.out.println("ProfileController.doDisplay():::");
		System.out.println(profileRequest.getEmail());
		
//		profileService.createProfile(profileRequest);
		
		int id = profileService.createProfile(profileRequest);
		System.out.println(" Proile created and id is " + id);
		
		return "profile-confirmation";		
	}

}
