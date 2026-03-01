package com.kodewala.collection.streamapi;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FlatMapString {

	public static void main(String[] args) {
		
		
	List<List<String>> word=	Arrays.asList(Arrays.asList("Abk","Cmpunk","SRoman"),Arrays.asList("Seth","Sdean","Shield"),Arrays.asList("sheamus","619","rko"));

	System.out.println(word);
	
//	List<String>output=word.stream().flatMap(list->list.stream()).collect(Collectors.toList());
//	
//	System.out.println(output);
	
	
	List<String>output=word.stream().flatMap(list->list.stream()).filter(w ->w.startsWith("S")).map(w->w.toUpperCase()).collect(Collectors.toList());
	
	System.out.println(output);
	}

}
