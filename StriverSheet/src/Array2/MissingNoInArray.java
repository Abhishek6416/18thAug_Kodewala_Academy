package Array2;

public class MissingNoInArray {

	
	public static void main(String[] args) {
		
		
		int[]nums= {0, 2, 3, 1, 4};
		
		for(int i=0;i<=nums.length;i++) {
			int flag=0;
			for(int j=0;j<nums.length-1;j++) {
				
				if(nums[j]==i) {
					flag=1;
					break;
				}
			}
			
			if(flag==0)
				System.out.println(i);
			
			
			
		}
	}
}
