package com.kodewala.threads.itc;


class CommonEssentials{
	
	int data;
	boolean flag=false;

	
	
	public synchronized void displayProductionThread(int n) throws InterruptedException {
		
		if(flag) {
			System.out.println("Thread started to produce");
			wait();
		}
		data=n;
		System.out.println("Thread started to produce "+data);
		flag=true;
		notify();
	}
	
	
	public synchronized void displayConsumptionThread() throws InterruptedException {
		
		if(!flag) {
			System.out.println("Started to consume thread ");
			wait();
		}
		
		System.out.println("Thread consumed "+data);
		flag=false;
		notify();
		
	}
	
	
	
}


class ThreadProduction extends Thread {
	
	CommonEssentials commonEssentials;
	
	public ThreadProduction(CommonEssentials _commonEssentials) {
		this.commonEssentials=_commonEssentials;
		
	}
	@Override
	public void run() {
		for(int i=0;i<10;i++) {
	           try {
				commonEssentials.displayProductionThread(i);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		
	}
	
}


class ThreadConsumption extends Thread{
	CommonEssentials commonEssentials;
	
	public ThreadConsumption(CommonEssentials _commonEssentials) {
		this.commonEssentials=_commonEssentials;
	}
	
	
	@Override
	public void run() {
		
		for(int i=0;i<10;i++) {
			try {
				commonEssentials.displayConsumptionThread();
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		
	}
}

public class DriverForITC3 {
	

	public static void main(String[] args) {

		
		CommonEssentials c1=new CommonEssentials();
		
		ThreadProduction t1=new ThreadProduction(c1);
		
		ThreadConsumption t2=new ThreadConsumption(c1);
		
           t1.start();
           t2.start();
		
	}

}
