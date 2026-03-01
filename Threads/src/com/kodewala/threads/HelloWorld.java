package com.kodewala.threads;

public class HelloWorld {

	public static void main(String[] args) {
	
		
		
		
		System.out.println("Hello from Kodewala Academy");
//		Now Which Thread is Executing the main JVM GIVES RESPONSIBILTY TO thread to perform certain process(Independent process)
		
		String threadName=Thread.currentThread().getName();
		
		
		System.out.println("Thread name is "+threadName);
		
		display();
		
		Driver driver=new Driver();
		driver.havingFun();
	}
	
	
	public static void display() {
		
		
		String threadName=Thread.currentThread().getName();
		System.out.println("This is new display Method");
		System.out.println("This is executed by which thread "+threadName);
	}

}
