package com.kodewala.threads;

public class DriverThread {
	
	public static void main(String[] args) {
		
		
		System.out.println("This is my MAIN started and executed by "+Thread.currentThread().getName());
		
		MyThread thread=new MyThread();
		thread.start();
//		if we want to give name to our custom thread we can do that like this
		thread.setName("T1");  //Thread Registered(Thread Scheduler)and Started
		
		MyThread thread2=new MyThread();
		
		thread2.start();
		thread2.setName("T2");
		
        System.out.println("Here it gets Ended "+Thread.currentThread().getName());		
		
        
//        Here total 3 threads are running now which thread will execute when depend on CPU
//        MAIN THREAD T1 & T2 Total 3 threads each will run accordingly
	}

}



class MyThread extends Thread{
	
	@Override
	public void run() {
		
		System.out.println("This is my thread that we have created "+Thread.currentThread().getName());
		
	}
}
