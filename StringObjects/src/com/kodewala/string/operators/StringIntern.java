package com.kodewala.string.operators;

public class StringIntern {

	public static void main(String[] args) {
		
		
		String s1="Kodewala";
		String s2="Academy";
		
	String s3=new String("Academy");
	
	System.out.println(s2==s3);
	
	s3=s3.intern();
	
	System.out.println(s3==s2);

	}

}
