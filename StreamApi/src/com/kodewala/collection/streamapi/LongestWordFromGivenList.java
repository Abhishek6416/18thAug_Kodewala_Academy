package com.kodewala.collection.streamapi;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class LongestWordFromGivenList {

	
	
	public static void main(String[] args) {
		
		
		List<String>inputList=Arrays.asList
                ("i","i","going","i","am","going","blr","ahm","Bangalore","bnr","blr","ahm","india","blr","india","am","dubai","eng","dubai");

		
	
		
		Optional<String>output=
				inputList.stream().max(Comparator.comparingInt(w->w.length()));		
		
		System.out.println(output.get());
	}
}
