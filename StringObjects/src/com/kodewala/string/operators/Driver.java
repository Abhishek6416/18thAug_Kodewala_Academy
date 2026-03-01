package com.kodewala.string.operators;





class Person{
	
	String name;

	public Person(String name) {
		super();
		this.name = name;
	}
	
	
}

public class Driver {

	public static void main(String[] args) {
		
		Person p1=new Person("abk");
		Person p2=new Person("abk");
		
		System.out.println(p1==p2);
		System.out.println(p1.equals(p2));
		
		String s1="abk";
		String s2="abk";
		String s3="abk";
		
		
		System.out.println(s1==s2);
		System.out.println(s1.equals(s3));
		System.out.println(s2==s3);
		System.out.println(s3==s1);
		s1="kumar";
		
		System.out.println(s1==s2);
		
		
		
	}

}
