package com.kodewala.threads;


class Cooking implements Runnable{
	
	public void isCooking() throws InterruptedException {
		System.out.println("Cooking is getting Started...... "+Thread.currentThread().getName());
		Thread.sleep(3000);
		System.out.println("Cooking is in Process and Finally its done "+Thread.currentThread().getName());
	}
	
	
 public void run() {
	 
	 try {
		isCooking();
	} catch (InterruptedException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
 }
	
}




public class Driver1 {

	public static void main(String[] args) throws InterruptedException {
		Thread t1=new Thread(new Cooking());
		t1.setName("T1");
		t1.start();
//		main thread(Current Thread)will join the T1 ,main thread will wait until previous operations is done
		t1.join();
		display();
		

	}
	
	public static  void display() {
		System.out.println("SERVING STARTED........ "+Thread.currentThread().getName());
	}

}
