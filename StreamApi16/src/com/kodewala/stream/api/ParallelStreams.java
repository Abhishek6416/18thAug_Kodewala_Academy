package com.kodewala.stream.api;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class ParallelStreams {

	public static void main(String[] args) {

List<String>inputList=Arrays.asList("AHM","Blr","Afg","Del","Hyd","Bali");

//It is Sequential Stream is single Threaded so it is slowere as compared to parallel
List<String>output=inputList.stream().filter(w->w.startsWith("A")).collect(Collectors.toList());

System.out.println(output);


//ParallerStream is multithreaded so it is faster than the sequential Stream(Single threaded)
List<String>parallelOutput=inputList.parallelStream().filter(W->W.startsWith("B")).collect(Collectors.toList());


System.out.println(parallelOutput);

	}

}
