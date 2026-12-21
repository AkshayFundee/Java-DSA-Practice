/*two sum problem
Input: nums = [2,7,11,15], target = 9
Output: [0,1]
Explanation:
The sum of nums[0] and nums[1] is 2 + 7 = 9, which equals the target.
 Therefore, the indices [0, 1] are returned.
*/

import java.util.*;
class TwoSum{
	public static void main(String[] args){
		int[] arr={3,2,4};
		int target=6;
		System.out.println(Arrays.toString(function(arr,target)));
	}
	static int[] function(int[] arr,int target){
	   
		for(int i=0;i<arr.length;i++){
			for(int j=i+1;j<arr.length;j++){
				if(arr[i]+arr[j]==target)
				return new int[]{i,j};
			}
		}
		return new int[]{-1,-1};
}
}
