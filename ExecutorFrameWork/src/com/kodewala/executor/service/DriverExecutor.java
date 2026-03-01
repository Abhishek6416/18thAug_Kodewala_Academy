package com.kodewala.executor.service;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

class TaskExecutor implements Callable<Integer>{
	
	int a1;
	int a2;
	
	
	public TaskExecutor(int _a1,int _a2) {
		this.a1=_a1;
		this.a2=_a2;
		
	}

	@Override
	public Integer call() throws Exception {
		
		return a1*a2;
	}
	
}

public class DriverExecutor {

	public static void main(String[] args) throws InterruptedException, ExecutionException {
		
		
		ExecutorService serv=Executors.newCachedThreadPool();
		
		Future<Integer>result=serv.submit(new TaskExecutor(5,4));
		
		System.out.println(result.get());
	
		
		

	}

}
