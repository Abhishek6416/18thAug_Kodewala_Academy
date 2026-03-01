package com.uber.ride.entity;

import com.uber.driver.entity.DriverEntity;
import com.uber.rider.entity.RiderEntity;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity

@Table(name = "rides")
public class RideEntity {
	
	
	

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    // JOIN WITH RIDER
    @ManyToOne
    @JoinColumn(name = "rider_id")
    private RiderEntity rider;

    // JOIN WITH DRIVER
    @ManyToOne
    @JoinColumn(name = "driver_id")
    private DriverEntity driver;

    private String source;
    private String destination;
    private double fare;

    @Enumerated(EnumType.STRING)
    private RideStatus status;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public RiderEntity getRider() {
		return rider;
	}

	public void setRider(RiderEntity rider) {
		this.rider = rider;
	}

	public DriverEntity getDriver() {
		return driver;
	}

	public void setDriver(DriverEntity driver) {
		this.driver = driver;
	}

	public String getSource() {
		return source;
	}

	public void setSource(String source) {
		this.source = source;
	}

	public String getDestination() {
		return destination;
	}

	public void setDestination(String destination) {
		this.destination = destination;
	}

	public double getFare() {
		return fare;
	}

	public void setFare(double fare) {
		this.fare = fare;
	}

	public RideStatus getStatus() {
		return status;
	}

	public void setStatus(RideStatus status) {
		this.status = status;
	}
    
    
    


}
