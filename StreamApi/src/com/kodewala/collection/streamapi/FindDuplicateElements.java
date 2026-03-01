package com.kodewala.collection.streamapi;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class FindDuplicateElements {

	public static void main(String[] args) {
	
//		here we are finding only duplicate elements using Set 
		List<String>list=Arrays.asList("Bangalore","BLR","BLR","Chennai","AHM","AHM");
		
//		we Set stores only unique elements so we are adding the elements that set has not added that is duplicate elements
		Set<String>set=new HashSet<>();
		
		List<String>outputList=list.stream().filter(e->!set.add(e)).collect(Collectors.toList());
		
		System.out.println(outputList);
		
		
	}

}
