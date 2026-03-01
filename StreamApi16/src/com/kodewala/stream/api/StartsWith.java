package com.kodewala.stream.api;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StartsWith {

	public static void main(String[] args) {
		
		
		
	List<String>inputList=	Arrays.asList("blr","mumbai","baloch");
	
	
//	here this collect(Collectors.toList())return modifiable list it can be modified that is something can be added extrenally
	List<String>output=inputList.stream().filter(w->w.startsWith("b")).collect(Collectors.toList());
	
	output.add("Hello");
	System.out.println(output);
	
	
//	two list is returning unmodifiable list that cannot be changed(we cannot add anything) it is introduced in JAVA 16
	List<String>outputOfTwoList=inputList.stream().filter(w->w.startsWith("b")).toList();
	outputOfTwoList.add("Bye");
	System.out.println(outputOfTwoList);
	}

}
