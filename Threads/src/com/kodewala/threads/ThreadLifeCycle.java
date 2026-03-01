package com.kodewala.threads;

public class ThreadLifeCycle implements Runnable {
	
	
	
	@Override
	public void run() {
		System.out.println("Thread is Running "+Thread.currentThread().getName());   //Running Whn CPU ALLOWED TO
		
	}      //Terminated

	public static void main(String[] args) throws InterruptedException {
		
		
		
		Thread t1=new Thread(new ThreadLifeCycle());  //new Thread obj Created
		t1.start();  //at runnable CPU will process the operation till then Thread Scheduler has registered
		t1.start();
	
		Thread.sleep(1000); //it will stop the current tHREAD
	}

	

}
