package com.uber.driver.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uber.driver.entity.DriverEntity;

public interface DriverRepository extends JpaRepository<DriverEntity, Integer>{

}
