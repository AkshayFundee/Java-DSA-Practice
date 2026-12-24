//https://leetcode.com/problems/concatenation-of-array
import java.util.Arrays;
class Con{
	public static void main(String[] args){
		int[] arr1 = {10, 20, 30};
		int[] arr2 = new int[arr1.length];
		System.out.println(Arrays.toString(arr2));
		
		for(int i=0;i<arr1.length;i++){
			arr2[i]=arr1[i];
		}
		int[] result = new int[arr1.length + arr2.length];
		System.out.println(Arrays.toString(result));
		
		for (int i = 0; i < arr1.length; i++) {
            result[i] = arr1[i];
        }
       
		for (int i = 0; i < arr2.length; i++) {
            result[i + arr1.length] = arr2[i];
        }
		System.out.println(Arrays.toString(result));
		
	}
}