package com.kodewala.completable.future;

import java.util.concurrent.CompletableFuture;

public class CompletableAsync {

	public static void main(String[] args) {


		
		
		
		
		System.out.println("Starting the task");
		long startTime=System.currentTimeMillis();		
		         CompletableFuture<Integer>c1= CompletableFuture.supplyAsync(()->calculateLatePayCharge());
				CompletableFuture<Integer>c2=CompletableFuture.supplyAsync(()->totalCardSpend());
				CompletableFuture<Integer>Result=c1.thenCombine(c2, (a,b)->a+b);

				
			System.out.println(Result.join());
		         
		         long endTime=System.currentTimeMillis();
		         System.out.println("tOTAL tIME tAKE "+(endTime-startTime)+ " ms");
	}
	
	
	
	public static Integer calculateLatePayCharge() {
		sleep();
		return 2310;
	}

	
	public static Integer totalCardSpend() {
		sleep();
		return 90010;
	}

	
	public static  void sleep() {
		try {
			Thread.sleep(10000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}

//WAP TO CALCULATE THE TOTAL LATE FEES BASED ON TOTAL SPEND IN LASTMONTG
