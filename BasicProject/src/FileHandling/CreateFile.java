package FileHandling;
import java.io.File;
import java.io.IOException;

public class CreateFile {
	
	public static void main(String[] args) {
		
		try {
			
			File file=new File("abk.txt");
			
			if(file.createNewFile()) {
				System.out.println("created"+file.getName());
				
			}else {
			System.out.println("already exist");
			}
			
		}
		catch(IOException e) {
			System.out.println(e);
			
		}
		
	}

}
