package Array2;
import java.util.*;

public class MoveZerosToEnd {
	
	
	public static void main(String[] args) {
		
		int[]nums= {0,2,0,3,5,7,0,9,3};
		
		
		ArrayList<Integer>al=new ArrayList<>();
		
		
		for(int i=0;i<nums.length;i++) {
			if(nums[i]!=0) {
				al.add(nums[i]);
			}
		}
		
		int n=al.size();
		
		for(int i=0;i<n;i++) {
			nums[i]=al.get(i);
		}
		
		for(int i=n;i<nums.length;i++) {
			nums[i]=0;
		}
		
		for(int i=0;i<nums.length;i++) {
			System.out.println(nums[i]);
		}
	}

}
