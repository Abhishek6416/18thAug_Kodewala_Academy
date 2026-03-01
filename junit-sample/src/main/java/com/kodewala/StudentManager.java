package com.kodewala;

import java.util.ArrayList;
import java.util.List;

public class StudentManager {
	
	
public List<String>studentList;
	
	
	
	public StudentManager() {
		this.studentList=new ArrayList<String>();
	}
	
	
	
	public void addStudent(String name) {
		if(name==null || name.isEmpty()) {
			throw new IllegalArgumentException("no data found");
		}else {
			studentList.add(name);
		}
		
	}

}
