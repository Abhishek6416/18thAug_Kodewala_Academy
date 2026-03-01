package com.uber.rider.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.uber.rider.entity.RiderEntity;

@Repository
public interface RiderRepository extends JpaRepository<RiderEntity, Integer>{
	

}
