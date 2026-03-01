package com.uber.driver.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.uber.driver.entity.DriverEntity;
import com.uber.driver.request.DriverRequest;
import com.uber.driver.service.DriverService;

@RestController
@RequestMapping("/driver")
public class DriverController {
	
	@Autowired
	DriverService driverService;
	
	@PostMapping("/generateDriver")
	public String generateDriver(@RequestBody DriverRequest driverRequest) {
		
		
		System.out.println("DriverController.generateDriver():::::");
		
		
		String response=driverService.createDriver(driverRequest);
		
		return response;
		
	}
	
	
	  // GET DRIVER BY ID
    @GetMapping("/getDriver/{id}")
    public DriverEntity getDriver(@PathVariable int id) {
        return driverService.getDriverById(id);
    }

    // UPDATE AVAILABILITY
    @PutMapping("/updateAvailability/{id}/{availability}")
    public String updateAvailability(
            @PathVariable int id,
            @PathVariable boolean availability) {

        return driverService.updateAvailability(id, availability);
    }

    // DELETE DRIVER
    @DeleteMapping("/deleteDriver/{id}")
    public String deleteDriver(@PathVariable int id) {
        return driverService.deleteDriver(id);
    }

}
