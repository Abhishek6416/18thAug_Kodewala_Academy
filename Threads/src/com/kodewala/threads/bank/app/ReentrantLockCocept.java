package com.kodewala.threads.bank.app;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

class OrderJewellery{
	
	ReentrantLock reentrantLock=new ReentrantLock();
	
	public void doDisplay() throws InterruptedException {
		System.out.println("Ordering Started");
		
//		Here this lock we can manually handle depending on how much time this lock we need to put
//		Here in this lock there will be never ever deadlock situation would come
//		reentrantLock.lock();
		
		reentrantLock.tryLock(1000,TimeUnit.MICROSECONDS);
		System.out.println("Custom Thread lock started and from here single thread is acting in this block ");
		for(int i=0;i<20;i++) {
			if(i%2==0) {
				System.out.println("Number after applying Lock is "+i+" "+Thread.currentThread().getName());
			}
		}
		reentrantLock.unlock();
		
		
	}
	
}


class RentrantThread extends Thread{
	
	OrderJewellery orderJewellery;
	
	public  RentrantThread(OrderJewellery _orderJewellery) {
		this.orderJewellery=_orderJewellery;
		
	}
	
	public void run() {
		try {
			orderJewellery.doDisplay();
		} catch (InterruptedException e) {
			
			e.printStackTrace();
		}
	}
}

public class ReentrantLockCocept {

	public static void main(String[] args) {
		
		
		OrderJewellery order=new OrderJewellery();
		RentrantThread t1=new RentrantThread(order);
		t1.setName("T1");
		t1.start();
		
		
		

	}

}
