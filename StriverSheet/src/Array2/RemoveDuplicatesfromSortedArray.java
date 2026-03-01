package Array2;

public class RemoveDuplicatesfromSortedArray {
	
	public static void main(String[] args) {
		
		
		int []arr= {2,2,2,3,4,5,6,7,7,7,8,9};
		
		
		int i=0;
		for(int j=1;j<arr.length;j++) {
			
			if(arr[i]!=arr[j]) {
				i++;
				arr[i+1]=arr[j];
			}
		}
		
		
		for(int j=0;j<arr.length;j++) {
			System.out.println(arr[j]);
		}
		
	}

}
