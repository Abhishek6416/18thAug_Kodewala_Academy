package com.uber.rider.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.uber.UberRideBookingSystemApplication;
import com.uber.rider.entity.RiderEntity;
import com.uber.rider.repository.RiderRepository;
import com.uber.rider.request.RiderRequest;

@Service
public class RiderService {

    
	
	
	@Autowired
	RiderRepository riderRepository;


    
	
	public String createRider(RiderRequest riderRequest) {
		
		
System.out.println("RiderService.createRider()::::::::::");

             RiderEntity riderEntity=new RiderEntity();
             
             riderEntity.setName(riderRequest.getName());
             riderEntity.setEmail(riderRequest.getEmail());
             riderEntity.setPhone(riderRequest.getPhone());
             riderEntity.setCurrentLocation(riderRequest.getCurrentLocation());
             
             
             
             riderEntity=riderRepository.save(riderEntity);
             
             int orderId=riderEntity.getId();
     		
     		if(orderId>0) {
     			
     			return "Order has been placed "+orderId;
     		}
     		
     		
     		
     		 return "Order not placed";
     	}
		
	
	// GET RIDER BY ID
	public RiderEntity getRiderById(int id) {

	    System.out.println("RiderService.getRiderById()::::::::::");

	    return riderRepository.findById(id).orElse(null);
	}


	// UPDATE RIDER
	public String updateRider(int id, RiderRequest riderRequest) {

	    System.out.println("RiderService.updateRider()::::::::::");

	    RiderEntity riderEntity = riderRepository.findById(id).orElse(null);

	    if (riderEntity == null) {
	        return "Rider not found with id " + id;
	    }

	    riderEntity.setName(riderRequest.getName());
	    riderEntity.setEmail(riderRequest.getEmail());
	    riderEntity.setPhone(riderRequest.getPhone());
	    riderEntity.setCurrentLocation(riderRequest.getCurrentLocation());

	    riderRepository.save(riderEntity);

	    return "Rider updated successfully with id " + id;
	}


	// DELETE RIDER
	public String deleteRider(int id) {

	    System.out.println("RiderService.deleteRider()::::::::::");

	    RiderEntity riderEntity = riderRepository.findById(id).orElse(null);

	    if (riderEntity == null) {
	        return "Rider not found with id " + id;
	    }

	    riderRepository.deleteById(id);

	    return "Rider deleted successfully with id " + id;
	}

	
	
	
	

}
