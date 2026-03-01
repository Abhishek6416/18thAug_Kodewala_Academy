package Array2;

public class SecondSmallestOptimal {
	
	public static void main(String[] args) {
		
		int [] arr= {2,5,3,9,1,7};
		
		int smallest=arr[0];
		
		int second=Integer.MAX_VALUE;
		
		for(int i=0;i<arr.length;i++) {
			
			if(arr[i]<smallest) {
				second=smallest;
				smallest=arr[i];
			}
			
			else if(arr[i]<second && arr[i]!=smallest) {
				second=arr[i];
			}
		}
		System.out.println(second);
	}

}
