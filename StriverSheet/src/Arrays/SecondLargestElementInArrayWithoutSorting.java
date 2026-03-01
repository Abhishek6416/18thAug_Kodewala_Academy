package Arrays;
import java.util.*;
public class SecondLargestElementInArrayWithoutSorting {
	
	
	public static void main(String[] args) {
		
		int[] arr= {1,8,5,9,4,6};
		
		Arrays.sort(arr);
		
		int smallest=arr[0];
		int second=0;
		
		for(int i=1;i<arr.length;i++) {
			if(arr[i]!=smallest) {
				second=arr[i];
				break;
			}
			
			
		}
//		System.out.println(second);
		System.out.println(second);
	}

}
