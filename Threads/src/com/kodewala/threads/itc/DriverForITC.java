package com.kodewala.threads.itc;
//INTERTHREAD COMMUNICATION

class SharedObj{
	
	int data;
	boolean flag=false;
	
//	Here we can feel that 2 threads are working internally p1 & c1 and two methods are getting executed parallely 
//	so whatever condition would get satisfied it would execute that method and as soon as notify or wait method gets called
//	it will work accordingly if one is at wait it will work or one is at notify it will work
//	wait -->It releases the objectlock //sleep doesnt releases the object lock
	
//	notify ,wait all these belongs to object class it dosen't belongs to Thread
	
//	what will happend if no synchronized and wait method is called it will search of object lock that comes with synchronized
	public synchronized void produceData(int n) throws InterruptedException {
		
		if(flag) {
			System.out.println("Produce is waiting a data to be consumed");
			wait();
//			Thread.sleep(3000);
		}
		data=n;
		System.out.println("Produced data....."+data+ "and notifying the consumer...");
	    flag=true;
	    notify();
		
	}
	
	public synchronized void consumeData() throws InterruptedException {
		
		
		if(!flag) {
			System.out.println("Consumer is waiting for data to be produced......");
			wait();
//			Thread.sleep(3000);
			
		}
		
		System.out.println("Consuming data....."+data+"Notifying the producer");
		flag=false;
		notify();
		
	}
	
}



class Produce  extends Thread{
	SharedObj sharedobj;
	
	public Produce(SharedObj _sharedobj) {
		this.sharedobj=_sharedobj;
		
	}
	
	
	public void run() {
		
		for(int i=0;i<10;i++) {
			try {
				sharedobj.produceData(i);
				
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
	
}

class Consumer extends Thread{
	
	SharedObj sharedobj;
	
	public Consumer(SharedObj _sharedobj) {
		this.sharedobj=_sharedobj;
	}
	
	
	public void run() {
		
		for(int i=0;i<10;i++) {
			try {
				sharedobj.consumeData();
				
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
	
}

public class DriverForITC {
	
	

	public static void main(String[] args) {
		
		SharedObj sharedobj=new SharedObj();
		
		Produce p1=new Produce(sharedobj);
		
		Consumer c1=new Consumer(sharedobj);
		
		
		p1.start();
		c1.start();
		
	}

}
