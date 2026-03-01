package com.kodewala.threads.itc;


class SharedObject{
	
	int data;
	boolean flag=false;
	
	
	public  synchronized void produceDisplayData(int n) throws InterruptedException {
		
		if(flag) {
			System.out.println("Thread will start producing data "+" "+Thread.currentThread().getName());
			wait();
			
		}
		
		data=n;
		System.out.println("Thread is executing outside the true "+data+" thread is working "+" "+Thread.currentThread().getName());
		flag=true;
		notify();
		
		
		
		
	}
	
	
	public synchronized void consumeDisplayData() throws InterruptedException {
		
		if(!flag) {
			System.out.println("Thread starts consuming data "+" "+Thread.currentThread().getName());
			wait();
		}
		
		System.out.println("Thread starts executing and cosumed data "+data+" " +Thread.currentThread().getName());
		flag=false;
		notify();
		
		
		
	}
	
}


class ProduceD extends Thread{
	SharedObject sharedObject;
	
	public ProduceD(SharedObject _sharedObject) {
		this.sharedObject=_sharedObject;
		
	}
	
	public void run() {
		
		for(int i=0;i<10;i++) {
			try {
				sharedObject.produceDisplayData(i);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
	
}

class ConsumeD extends Thread{
	SharedObject sharedObject;
	
	public ConsumeD(SharedObject _sharedObject) {
	this.sharedObject=_sharedObject;
		
	}
	
	public void run() {
		for(int i=0;i<10;i++) {
			try {
				sharedObject.consumeDisplayData();
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
	
}

public class DriverForITC1 {
	

	public static void main(String[] args) {
		
		SharedObject sharedobj=new SharedObject();
		
		
		ProduceD t1=new ProduceD(sharedobj);
		t1.setName("T1");
		
		ConsumeD t2=new ConsumeD(sharedobj);
		t2.setName("T2");
		
		
	 t1.start();
	 t2.start();
		
		
	}

}
