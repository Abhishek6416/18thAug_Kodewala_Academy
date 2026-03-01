package com.kodewala.threads;

public class ThreadOddEvenFirst implements Runnable {
	
	
	@Override
	public void run() {

      for(int i=0;i<20;i++) {
    	  
    	  if(i%2!=0) {
    		  System.out.println("Number is odd "+ i +" "+Thread.currentThread().getName());
    		  
    	  }
      }
		
	}
	
	
	
	

	public static void main(String[] args) throws InterruptedException {
		Thread t1=new Thread(new ThreadOddEvenFirst());
		t1.setName("T1");
		t1.start();
		
		Thread.sleep(2000);
		
		Thread t2=new Thread(new ThreadOddEvenFirst());
		t2.setName("T1");
		t2.start();

	}

	

}
