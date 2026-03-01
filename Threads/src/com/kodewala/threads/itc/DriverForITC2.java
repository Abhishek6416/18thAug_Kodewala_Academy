package com.kodewala.threads.itc;


class CommonObject{
	
	int data;
	boolean flag=false;
	
	
	public synchronized void displayProduceThread(int n) throws InterruptedException {
		
		if(flag) {
			System.out.println("Thread started to produce ");
			wait();
		}
		data=n;
		System.out.println("Thread producing");
		flag=true;
		notify();
		
	}
	
	public synchronized void displayConsumeThread() {
		
		if(!flag) {
			System.out.println("Thread started to consume "+Thread.currentThread().getName());
			
		}
		
		System.out.println("Thread Consumed");
		flag=false;
		notify();
		
	}
	
	
}



class ProduceThread extends Thread{
	CommonObject commonobj;
	
	public ProduceThread(CommonObject _commonobj) {
		 this.commonobj=_commonobj;
		
	}
	
	public void run() {
		for(int i=0;i<10;i++) {
			try {
				commonobj.displayProduceThread(i);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
	
}


class ConsumeThread extends Thread{
	CommonObject commonobj;
	
	public ConsumeThread(CommonObject _commonobj) {
		this.commonobj=_commonobj;
		
	}
	
	public void run() {
		for(int i=0;i<10;i++) {
			commonobj.displayConsumeThread();
		}
	}
	
	
	
}


public class DriverForITC2 {

	
	
	
	
	public static void main(String[] args) {
		
		CommonObject c1=new CommonObject();
		
		
		ProduceThread t1=new ProduceThread(c1);
		t1.setName("T1");
		
		ConsumeThread t2=new ConsumeThread(c1);
		t1.setName("T2");
		
		t1.start();
		
		t2.start();
		
	}

}
