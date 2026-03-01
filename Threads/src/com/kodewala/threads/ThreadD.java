package com.kodewala.threads;

public class ThreadD implements Runnable{

	
	
	@Override
	public void run() {

    for(int i=0;i<20;i++) {
    	
    	
    	
    	try {
			Thread.sleep(1000);
		} catch (Exception e) {
			e.printStackTrace();
		}
	if(i%2==0) {
		System.out.println("Even no is "+i+" "+Thread.currentThread().getName());
	}
}
	}
	public static void main(String[] args) {
		
		
		Thread t1=new Thread(new ThreadD());
		t1.setName("T1");
//		t1.run(); 
//		if we call directly run without start it is not even registering the thread no new thread created
//		only main thread is getting called directly no new Thread is created till we call start method
//		no new thread is registered so no new thread is created so it become single threaded it makes a normal func call
		t1.start();
	}
//WAP AND PRINT ODD AND EVEN NUMBER.Make sure you print the all the odd number first and all the even number later
	

}
