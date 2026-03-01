package FileHandling;
import java.io.File;
import java.io.FileWriter;

import java.io.IOException;

public class WriteAFile {
	
	public static void main(String[] args) {
		
		try {
			
			FileWriter writer=new FileWriter("abk.txt");
			
			writer.write("hello hello");
			writer.close();
	}catch(IOException e) {
		System.out.println(e);
		e.printStackTrace();
	}
		
	}

}
