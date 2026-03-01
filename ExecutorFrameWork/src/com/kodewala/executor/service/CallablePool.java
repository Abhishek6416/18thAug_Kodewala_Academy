package com.kodewala.executor.service;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

class Task1 implements Callable<Integer>{

	@Override
	public Integer call() throws Exception {
		
	int sum=4+5;
		
		
		return sum;
	}
	
}

public class CallablePool {

	public static void main(String[] args) throws InterruptedException, ExecutionException {
		
		
		ExecutorService service=Executors.newCachedThreadPool();//Create Dynamic Thread

		for(int i=0;i<5;i++) {
			Future<Integer>result=service.submit(new Task1());
			
			
			System.out.println(result.get());
		}

	}

}
