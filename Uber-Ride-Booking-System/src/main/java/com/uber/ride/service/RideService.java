package com.uber.ride.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.uber.driver.entity.DriverEntity;
import com.uber.driver.repository.DriverRepository;
import com.uber.ride.entity.RideEntity;
import com.uber.ride.entity.RideStatus;
import com.uber.ride.repository.RideRepository;
import com.uber.ride.request.RideRequest;
import com.uber.rider.entity.RiderEntity;
import com.uber.rider.repository.RiderRepository;

@Service
public class RideService {
	
 
	

    @Autowired
    private RideRepository rideRepository;

    @Autowired
    private RiderRepository riderRepository;

    @Autowired
    private DriverRepository driverRepository;

   
   

  s

}
