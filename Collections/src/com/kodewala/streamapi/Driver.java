package com.kodewala.streamapi;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Driver {
	
	public static void main(String[] args) {
//		i have a list of words and need to find the word starting with 'A'
		
		
		List<String>words=Arrays.asList("apple","Ahemdabad","cat","another","abpu");
		
		
//		convert input list to stream
		
		Stream<String>stream=words.stream();
		
//		appply filter on the stream
		
//		Stream<String>filterdStream=stream.filter(word->word.toUpperCase().startsWith("A"));
		Stream<String>filtredStream=stream.filter(word->word.toUpperCase().length()>=5);

	//		collection and filtered data
		
		List<String>output=filtredStream.collect(Collectors.toList());
		
		System.out.println(output);
	}

}
