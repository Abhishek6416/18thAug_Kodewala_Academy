package com.uber.rider.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import com.uber.UberRideBookingSystemApplication;
import com.uber.rider.entity.RiderEntity;
import com.uber.rider.request.RiderRequest;
import com.uber.rider.service.RiderService;

@RestController
@RequestMapping("/riders")
public class RiderController {

 @Autowired 
RiderService riderService;
	
	@PostMapping("/createRider")
	public String generateRider(@RequestBody RiderRequest riderRequest) {
		System.out.println("Controller started");
		
		
String response=
		riderService.createRider(riderRequest);
		return response;
		
	}
	
	
	
	// GET RIDER BY ID
	@GetMapping("/getRider/{id}")
	public RiderEntity getRiderById(@PathVariable int id) {

	    System.out.println("Controller getRiderById started");

	    return riderService.getRiderById(id);
	}


	// UPDATE RIDER
	@PostMapping("/updateRider/{id}")
	public String updateRider(
	        @PathVariable int id,
	        @RequestBody RiderRequest riderRequest) {

	    System.out.println("Controller updateRider started");

	    String response = riderService.updateRider(id, riderRequest);
	    return response;
	}


	// DELETE RIDER
	@DeleteMapping("/deleteRider/{id}")
	public String deleteRider(@PathVariable int id) {

	    System.out.println("Controller deleteRider started");

	    String response = riderService.deleteRider(id);
	    return response;
	}

	
	
	
	
}
