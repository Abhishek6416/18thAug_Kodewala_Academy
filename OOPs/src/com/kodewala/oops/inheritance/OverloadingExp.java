package com.kodewala.oops.inheritance;

public class OverloadingExp {
	
	int sum;
	int amount;
	public int add(int a,int b) {
		return a+b;
	}
	
	public int add(int a,int b,int c) {
		return a+b+c;
	}
	
	
	public static void main(String[] args) {
		
		
		OverloadingExp overloadingexp=new OverloadingExp();
		System.out.println(overloadingexp.add(67, 12));
	System.out.println(	overloadingexp.add(67, 12, 89));
		
	}

}
