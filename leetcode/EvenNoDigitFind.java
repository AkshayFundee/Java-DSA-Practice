/*Input: nums = [12,345,2,6,7896]
https://leetcode.com/problems/find-numbers-with-even-number-of-digits/description/
Output: 2
Explanation: 
12 contains 2 digits (even number of digits). 
345 contains 3 digits (odd number of digits). 
2 contains 1 digit (odd number of digits). 
6 contains 1 digit (odd number of digits). 
7896 contains 4 digits (even number of digits). 
Therefore only 12 and 7896 contain an even number of digits.*/


class EvenNumber{
	public static void main(String[] args){
		int[] nums={12,345,2,6,7896};
		int result = findNumbers(nums);
        System.out.println(result);

	}
	static int findNumbers(int[] nums){
		int evenCount = 0;
		for(int num:nums){
			
			int digits=0;
			while(num>0){
			  num=num/10;
			  digits++;
			}
			if(digits%2==0){
				evenCount++;
			}
		}
		return evenCount;
		
	} 
		
}
