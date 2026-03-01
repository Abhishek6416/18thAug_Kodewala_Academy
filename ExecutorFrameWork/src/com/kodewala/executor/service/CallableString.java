package com.kodewala.executor.service;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

class CallTask implements Callable<String>{

	@Override
	public String call() throws Exception {
		
		

          System.out.println("Callable is called");

           Thread.sleep(3000);
		return "Method started";
	}
	
}

public class CallableString {
	
	
	public static void main(String[] args) throws InterruptedException, ExecutionException {
		
		
		ExecutorService service=Executors.newCachedThreadPool();
		
		
		for(int i=0;i<10;i++) {
			
			
			Future<String>result=service.submit(new CallTask());
			
			System.out.println("BEFORE FUTURE.GET()");
			
			System.out.println(result.get());
			
			System.out.println("AFTER FUTURE.GET()");
		}
		
		
	}

}
