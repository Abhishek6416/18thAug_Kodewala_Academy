package com.kodewala.string.operators;

public class StringEquals {
	
	
	
	public static void main(String[] args) {
		
		
		String s1="aaaa";
		
		String s2="aaaa";
		
		
		String s3=new String("aaaa");
		
//		String s4="AABB";
		
		System.out.println(s1==s2);   //true
		System.out.println(s1==s3);    //false
		
		System.out.println(s1.equals(s3));  //true
		
	}

}
