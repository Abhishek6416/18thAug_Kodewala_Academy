package Array2;

public class ArraySorted {
	
	
	public static void main(String[] args) {
		
		int[]arr= {8,9,2,1,6,3};
		
		for(int i=1;i<arr.length;i++) {
			
			if(arr[i]>=arr[i-1]) {
				System.out.println("TRue");
			}
			else {
				System.out.println("false");
			}
		}
	}
	

}
