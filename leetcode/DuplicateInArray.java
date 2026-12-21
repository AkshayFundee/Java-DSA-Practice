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