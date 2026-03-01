package com.kodewala.string.operators;

public class StringUpperCase {

	public static void main(String[] args) {
		

		
		
		String[] input= {"Bangalore","bombay","Bendre","Hyd","Pune","Kol","Asan"};
		
//		output: BANGALORE 9
//		        LONDON 6
		
		for(int i=0;i<input.length;i++) {
		String s1=input[i];
		
		if(s1.length()>5) {
			System.out.println(s1 +" "+s1.length());
		}
		
//		if(s1.startsWith("B") || s1.startsWith("b")) {
//			System.out.println(s1);
//			
//		}
		
		
		if(s1.startsWith("B") ) {
			System.out.println(s1);
			
		}
		
		}
	}

}
