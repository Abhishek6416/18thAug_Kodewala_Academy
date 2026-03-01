package com.kodewala.string.operators;

public class NewString {
	
	public static void main(String[] args) {
		
		
		String s1="Abhishek";
		
		String s2=" Kr";
		
		System.out.println(s1.concat(s2));
		
		System.out.println("After not Assiging any refernce  variable after concating");
		s1.concat(s2);
		
		System.out.println(s1);
		
		System.out.println("After Assiging same varable after concating");
		s1=s1.concat(s2);
		
		System.out.println(s1);
		
		
		System.out.println("After Assiging to new  varable after concating");
		
		String s3=s1.concat(s2);
		
		System.out.println(s3);
	}

}
