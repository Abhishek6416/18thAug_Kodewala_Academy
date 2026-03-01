package com.kodewala;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class AddNumbersTests {

	
	
	static AddNumbers a1=null;
	
	@BeforeAll
	public static void setupBefore() {
		
		System.out.println("Creating Object");
		a1=new AddNumbers();
		 
	}
	
	@BeforeEach
	public  void beforeClean() {
		System.out.println("EXECUTING BEFORE EVERY TEST CASES");
		
	}
	
//	SONARQUEUE-->ADDED TO DO STATIC CODE REVIEW AND ALL code coverage
	
	@Test
	public void testingAddingNumbers() {
		
//		AddNumbers a1=new AddNumbers();
		
		int result=0;
		int expected=0;
		try {
			result = a1.addTwoNumber(20, 30);
			
			expected = 50;
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		assertEquals(expected, result);
		
	}
	 

	
	
//	
	@Test
	public void subtractingNumbers() {
		
//		AddNumbers a1=new AddNumbers();
		
		try {
			int result=a1.addTwoNumber(60, 30);
			
			int expected=90;
			
			assertEquals(expected, result);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

	
	@AfterEach
public  void setupAfterEach() {
	System.out.println("Executed after each");
}
	
	@AfterAll
	public static void setupAfterAll() {
		
		
		System.out.println("AAAfter Each");
		
	}
	 
}
