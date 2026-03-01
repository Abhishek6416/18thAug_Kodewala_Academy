package com.kodewala.threads;

public class MyThreads implements Runnable {
	
	
	
	@Override
	public void run() {
	System.out.println("My Thread is Running");
	
	
	for(int i=0;i<20;i++) {
		System.out.println("Thread is getting executed by "+i+" by this thread "+Thread.currentThread().getName());
	}
		
	}

	public static void main(String[] args) throws InterruptedException {
	
		
		Thread t1=new Thread(new MyThreads());  //Creating new Thread
		t1.setName("T1");
		t1.start(); //Starting the thread (it register thread and request for CPU time)
		
		
		
//		t1.sleep(1000);  //sleep method is use to make this thread wait for certain time
		Thread t2=new Thread(new MyThreads());
		t2.setName("T2");
		t2.start();
	}

	

}
