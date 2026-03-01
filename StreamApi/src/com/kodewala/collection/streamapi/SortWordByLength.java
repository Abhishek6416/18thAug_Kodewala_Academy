package com.kodewala.collection.streamapi;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class SortWordByLength {

	public static void main(String[] args) {
		List<String>inputList=Arrays.asList
                ("i","i","going","i","am","going","blr","ahm","blr","ahm","india","blr","india","am","dubai","eng","dubai");

		
		
		
		List<String>output=inputList.stream().sorted(Comparator.comparingInt(w->w.length())).collect(Collectors.toList());

		
		
		System.out.println(output);
	}

}
