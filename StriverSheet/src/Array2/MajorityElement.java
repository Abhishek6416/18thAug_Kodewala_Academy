package Array2;

public class MajorityElement {
	
	
	public static void main(String[] args) {
		
		
		int []nums= {2, 2, 1, 1, 1, 2, 2};		
		
		int count=0;
		int n=0;
		
		for(int i=0;i<nums.length;i++) {
			
			if(count==0) {
				 n=nums[i];
				count=1;
			}
			
			else if(nums[i]==n) {
				count++;
				
			}
			else {
				count--;
			}
			
		}
		int count1=0;
		for(int i=0;i<nums.length;i++) {
			
			if(nums[i]==n)count1++;
			
		
		}
		if(count1>(nums.length)/2) {
			
			System.out.println(n);
		}else {
			System.out.println("-1");
		}
	}

}
