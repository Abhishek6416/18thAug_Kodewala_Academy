package Arrays;

import java.util.Arrays;

public class LargestNoInArray {
	
//      public static void main(String[] args) {
//    	  
//     	int arr[] = {2,5,1,3,0};
//    	
//    	System.out.println("The largest element is" +sort(arr));
//
//      }
//      static int sort(int arr[]) {
//    	  
//    	  Arrays.sort(arr);
//    	  return arr[arr.length-1];
//      }
	
	public static void main(String[] args) {
		
		int arr[]= {2,5,3,6,9};
		int max=arr[0];
		
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>arr[0]);
			max=arr[i];
		}
		System.out.println(max);
		
	}

}
