package Strings;

public class ReverseOfAString {
	
	public static void main(String[] args) {
		
		String s="I AM ABK";
		
		String[]arr=s.split(" ");
		
		
		for(int i=arr.length-1;i>=0;i--) {
			System.out.print(arr[i]);
		}
	}

}
