package Array2;

public class NumberThatAppearsOnce {

	
	public static void main(String[] args) {
		
		
		int []nums= {1,1,2,3,4,4,3};
		 
		
		int ans=singleElement(nums);
		System.out.println(ans);
		
	}
	
	
	
	public static int singleElement(int[] arr) {
		
	
		
		for(int i=0;i<arr.length;i++) {
			
			int count=0;
			int num=arr[i];
			
			for(int j=0;j<arr.length;j++) {
				
				if(arr[j]==num) {
					count++;
				}
			}
			if(count==1)
				return num;
		}
		
		return -1;
		
	}
}
