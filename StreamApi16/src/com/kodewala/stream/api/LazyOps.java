package com.kodewala.stream.api;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class LazyOps {

	public static void main(String[] args) {
		
		
		List<String>inputList=Arrays.asList("Hello","Hi","Here","There","Himalayan");
		
//		find word starting with H
	Stream<String>filterOutput=	inputList.stream().filter(w->w.startsWith("H"));
	
//	converting it to uppercase doing everyops individually
	
	Stream<String>upperOutput=filterOutput.map(w->w.toUpperCase());
	
	System.out.println(upperOutput);
	
	List<String>output=upperOutput.toList();
	
	System.out.println(output);

	}

}
