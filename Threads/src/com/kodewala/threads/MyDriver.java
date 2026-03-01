package com.kodewala.threads;

public class MyDriver implements Runnable {
	@Override
	public void run() {

      for(int i=0;i<20;i++) {
    	  if(i%2==0) {
    		 System.out.println("Number is even "+i +"Executed by "+Thread.currentThread().getName());
    	  }
      }
		
	}
	
	
	

	public static void main(String[] args) {
		
		Thread t1=new Thread(new MyDriver());
		t1.setName("T1");
		t1.start();
		
		
		
		Thread t2=new Thread(new MyDriverOdd ());
		
		t2.setName("T2");
		t2.start();
		
		

	}

	

}
