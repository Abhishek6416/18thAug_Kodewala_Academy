package com.kodewala.threads.bank.app;



class Order{
	
	public void display() {
		
		System.out.println(" Here it is started "+Thread.currentThread().getName());
		System.out.println(" Here it is 2ndline started "+Thread.currentThread().getName());
		System.out.println(" Here itBusinedsss logic started "+Thread.currentThread().getName());
		System.out.println(" Here it finally operation started "+Thread.currentThread().getName());
		
//		ONLY CODE INSIDE THIS BLOCK IS THREAD SAFE
		synchronized(this){
			for(int i=0;i<5;i++)
			
			System.out.println(" Here it is started THREAD-SAFE "+i+" "+Thread.currentThread().getName());
		}
		
	}
	
//	IF METHOD IS STATIC IT LOOKS FOR CLASS LOCK AND EVERY CLASS HAS 1 LOCK
	public static void checkStatus() {
		
		synchronized(Order.class) {
			System.out.println("CLASS WILL ACCQUIRE THIS METHOD "+Thread.currentThread().getName());
			
		}
		
	}

	

	
}


class SynchronizedThread extends Thread{
	
	Order order;
	
	

	public SynchronizedThread(Order _order) {
		this.order=_order;
		
	}
	
	public void run() {
		order.display();
		Order.checkStatus();
		
	}
}

public class SynchronizedBlock {

	public static void main(String[] args) {
		
		Order order=new Order();
		
		
		SynchronizedThread t1=new SynchronizedThread(order);
		t1.setName("T1");
		t1.start();
	
		
	}

}
