package com.kodewala.executor.service;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

class Task extends Thread{
	
	@Override
	public void run() {
		
		System.out.println("eXECUTION sTARTED "+Thread.currentThread().getName());
		
		
		
	}
	
}
public class Driver {

	public static void main(String[] args) {
		
		
//		ExecutorService service=Executors.newCachedThreadPool();
		ExecutorService service=Executors.newFixedThreadPool(5);
		
		
          for(int i=0;i<100;i++) {
	         service.execute(new Task());
			
		}
		
		

	}

}
