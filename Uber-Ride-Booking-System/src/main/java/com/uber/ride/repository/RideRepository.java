package com.uber.ride.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uber.ride.entity.RideEntity;
import com.uber.rider.entity.RiderEntity;

public interface RideRepository extends JpaRepository<RiderEntity, Integer>{
	  // JOIN query using relationship
    List<RideEntity> findByRider_Id(int riderId);

}
