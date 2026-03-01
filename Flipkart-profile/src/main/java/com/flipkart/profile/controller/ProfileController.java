package com.flipkart.profile.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.flipkart.profile.request.ProfileRequest;
import com.flipkart.profile.service.ProfileService;

@Controller
public class ProfileController {

    @Autowired
    ProfileService profileService;

    // HOME PAGE
    @GetMapping("viewProfile")
    public String viewProfile() {
        return "myPage";
    }

    // CREATE
    @PostMapping("createProfile")
    public String createProfile(@ModelAttribute ProfileRequest profileRequest) {

        int id = profileService.createProfile(profileRequest);
        System.out.println("Profile created with ID: " + id);

        return "success";
    }

    // READ ALL
    @GetMapping("profileList")
    public String profileList(Model model) {

        model.addAttribute("profiles",
                profileService.fetchAllProfiles());

        return "profile-list";
    }
//
//    // EDIT PAGE
    
    @GetMapping("editProfile")
    public String editProfile(@RequestParam("id") int id, Model model) {

        model.addAttribute("profile",
                profileService.fetchProfileById(id));

        return "profile-form";
    }


    // updates
    @PostMapping("updateProfile")
    public String updateProfile(@ModelAttribute ProfileRequest profileRequest) {

        profileService.updateProfile(profileRequest);
        return "redirect:/profileList";
    }

  
    @GetMapping("deleteProfile")
    public String deleteProfile(@RequestParam("id") int id) {

        profileService.deleteProfile(id);
        return "redirect:/profileList";
    }

}
