package Arrays;
import java.util.*;

public class RemoveDuplicatesfromUnsortedArray {
	
	public static void main(String[] args) {
		
		int[]num= {2,4,9,1,2,9,7,6,1,2};
		
		Arrays.sort(num);
		
		int i=0;
		for(int j=1;j<num.length-1;j++) {
			if(num[j]!=num[i]) {
				num[i+1]=num[j];
				i++;
				
			}
			
			num[i]=num[num.length-1];
		}
		
		for(int k=0;k<num.length;k++) {
			System.out.println(num[k]);
		}

	}
}
