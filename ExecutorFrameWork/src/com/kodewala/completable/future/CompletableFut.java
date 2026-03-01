package com.kodewala.completable.future;



//class Fut{
//	
//	
//	public void sleep(int n) {
//		try {
//			Thread.sleep(n);
//		} catch (InterruptedException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
//	}
//	
//	public void doDisplay() {
//		
//		System.out.println("Process started");
//		sleep(10000);
//		System.out.println("Process about to end");
//		
//	}
//	
//	
//	public void doDisplay2(){
//		
//		System.out.println("Process->2 started");
//		sleep(10000);
//		System.out.println("Process  end");
//		
//	}
//	
//	
//	
//	
//}

public class CompletableFut {

	public static void main(String[] args)  {

		
		
		System.out.println("Main method started");
		
		
//		Fut f1=new Fut();
//		
//		f1.doDisplay();
//		f1.doDisplay2();
		
		doDisplay();
		doDisplay2();


	}
	
	public static void sleep(int n) {
		try {
			Thread.sleep(n);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public static void doDisplay() {
		
		System.out.println("Process started");
		sleep(10000);
		System.out.println("Process about to end");
		
	}
	
	
	public static  void doDisplay2(){
		
		System.out.println("Process->2 started");
		sleep(10000);
		System.out.println("Process  end");
		
	}

}
