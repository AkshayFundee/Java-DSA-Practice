/*217. Contains Duplicate
Example 1:
Input: nums = [1,2,3,1]
Output: true
Explanation:
The element 1 occurs at the indices 0 and 3.*/

class Solution {
    public boolean containsDuplicate(int[] nums) {
		
		Arrays.sort(num);//1,2,3,1=1,1,2,3
        for(int i=0;i<arr.length;i++){
			for(int j=i+1;j<arr.length;j++){
				if(arr[i]==arr[j]){
					return true;
				}
			}
		}return false;
    }
}