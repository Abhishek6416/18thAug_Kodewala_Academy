package com.kodewala.collection.streamapi;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class MapDriver {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		List<String>word=Arrays.asList("bombay","suniil","abk","aaarav","xyz","abc");
		
		

		
		List<String>output=word.stream().filter(w->w.length()>5.).map(w->w.toUpperCase()).collect(Collectors.toList());
		
		System.out.println(output);

	}

}
