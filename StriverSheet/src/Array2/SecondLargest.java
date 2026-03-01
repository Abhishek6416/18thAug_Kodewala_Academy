package Array2;

public class SecondLargest {
	
	public static void main(String[] args) {
		
		int[] arr= {1,2,5,9,4,6};
		
		int largest=arr[0];
		int secLargest=-1;
		
		for(int i=0;i<arr.length;i++) {
			
			if(arr[i]>largest) {
				largest=arr[i];
			}
		}
		  
		for(int i=0;i<arr.length;i++) {
			
			if(arr[i]>secLargest && arr[i]!=largest) {
				secLargest=arr[i];
			}
		}
		
		
		System.out.println(secLargest);
		}

}
