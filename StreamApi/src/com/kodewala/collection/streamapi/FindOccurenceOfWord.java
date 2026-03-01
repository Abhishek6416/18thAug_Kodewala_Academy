package com.kodewala.collection.streamapi;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class FindOccurenceOfWord {

	public static void main(String[] args) {
		
		
List<String>inputList=Arrays.asList
                      ("i","i","going","i","am","going","blr","ahm","blr","ahm","india","blr","india","am","dubai","eng","dubai");


      Map<Object, Long> output = inputList.stream().collect(Collectors.groupingBy(w->w,Collectors.counting()));


       System.out.println(output);
	}

}
