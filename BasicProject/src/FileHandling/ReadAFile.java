package FileHandling;

import java.io.FileNotFoundException;
import java.io.File;

import java.util.Scanner;

public class ReadAFile {
	
	public static void main(String[] args) {
		
		
		try {
			
			File file=new File("abk.txt"); 
			Scanner sc=new Scanner(file);
			
			while(sc.hasNextLine()) {
				String data=sc.nextLine();
				System.out.println(data);
			}
		}catch(FileNotFoundException e) {
			e.printStackTrace();
		}
		
				
	}

}
