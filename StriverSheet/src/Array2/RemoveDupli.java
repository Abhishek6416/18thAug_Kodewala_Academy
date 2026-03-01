package Array2;

import java.util.HashSet;

public class RemoveDupli {

	
	public static void main(String[] args) {
		

		
		
		
		int []arr= {1,1,2,2,3,3,4,4,5,6,6};
		
		int i=0;
		
		for(int j=1;j<arr.length;j++) {
			if(arr[i]!=arr[j]) {
				i++;
				arr[i]=arr[j];
			}
			
		}
		
		for(int j=0;j<i;j++) {
			System.out.println(arr[j]);
		}
	}
	
	
}








//int[] arr= {1,2,1,2,4,5,5,3};
//
//
//HashSet<Integer>set=new HashSet<>();
//
//for(int i=0;i<arr.length;i++) {
//	set.add(arr[i]);
//}
//
//
//System.out.println(set);

