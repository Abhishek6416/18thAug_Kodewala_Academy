package com.kodewala.inti.creation;

public class Student {
	
	
	int marks;
	static int passedCount=0;
	
	
	public Student() {
		
	}
	public Student(int marks) {
		
		
//		if(marks>=40) {
//			Student.passedCount=Student.passedCount+1;
//		}
	}
	
	
	
	
	
	{
		if(marks>=40) {
			Student.passedCount=Student.passedCount+1;
		}
	}
	
	public static void main(String[] args) {
		
		
		Student s1=new Student(56);
		Student s2=new Student(12);
		Student s3=new Student(78);
		Student s4=new Student(5);
		Student s5=new Student(3);
		Student s6=new Student(81);
		
		
		
		System.out.println(passedCount);
		
	}
	

}
