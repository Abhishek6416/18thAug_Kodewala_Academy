package com.uber.driver.service;
import com.uber.rider.controller.RiderController;
import com.uber.rider.entity.RiderEntity;
import com.uber.rider.request.RiderRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.uber.driver.entity.DriverEntity;
import com.uber.driver.repository.DriverRepository;
import com.uber.driver.request.DriverRequest;

@Service
public class DriverService {

    
	
	@Autowired
	DriverRepository driverRepository;

   
	public String createDriver(DriverRequest driverRequest) {
		
	System.out.println("DriverService.createDriver()::::::::");
	
	
	DriverEntity driverEntity=new DriverEntity();
	
	driverEntity.setAvailability(driverRequest.isAvailability());
	driverEntity.setCurrentLocation(driverRequest.getCurrentLocation());
	
	driverEntity.setName(driverRequest.getName());
	driverEntity.setPhone(driverRequest.getPhone());
	driverEntity.setVehicleNo(driverRequest.getVehicleNo());
	
	
	driverEntity=driverRepository.save(driverEntity);
		
	  int orderId=driverEntity.getId();
		
		if(orderId>0) {
			
			return "Order has been placed "+orderId;
		}
		
		
		
		 return "Order not placed";
	}
	
	
	public DriverEntity getDriverById(int id) {
		
		return driverRepository.findById(id).orElseThrow(null);
	}
	
	
	  // UPDATE DRIVER AVAILABILITY
    public String updateAvailability(int id, boolean availability) {

        DriverEntity driver = driverRepository.findById(id).orElse(null);

        if (driver == null) {
            return "Driver not found";
        }

        driver.setAvailability(availability);
        driverRepository.save(driver);

        return "Driver availability updated";
    }
    
    
    // DELETE DRIVER
    public String deleteDriver(int id) {

        DriverEntity driver = driverRepository.findById(id).orElse(null);

        if (driver == null) {
            return "Driver not found";
        }

        driverRepository.deleteById(id);
        return "Driver deleted successfully";
    }

	

}
