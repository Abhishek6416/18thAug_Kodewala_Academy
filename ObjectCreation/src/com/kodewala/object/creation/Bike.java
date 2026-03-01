package com.kodewala.object.creation;

public class Bike extends SuperBike {
	public Bike(){
		super("Ninja 650R");
		System.out.println(" After gng to super/Parent class it is coming back to its own class");
		
	}
	
	public static void main(String[] args) {
		Bike B1=new Bike();
		
	}

}
