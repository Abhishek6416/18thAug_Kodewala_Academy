package Strings;

public class Myexception extends Exception{
	
	public Myexception(String msg) {
		super(msg);
	}
	
	

}

class Pappu{
	
	static void pappu(int marks) throws Myexception {
		
		if(marks<40)
			throw new Myexception("pappu failed");
	}
}

class Main{
	
	
	public static void main(String[]args) throws Myexception {
		
		Pappu.pappu(35);
		
	}
}


