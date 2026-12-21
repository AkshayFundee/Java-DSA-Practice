class LinearRange{
	public static void main(String[] args){
		int[] arr={18,12,-7,3,14,28};
		int result=LinearRange(arr,3,1,4);
		System.out.println(result);
		}
		static int LinearRange(int[] arr,int target,int start,int end){
			for(int i=start;i<end;i++){
				if(target==arr[i]){
					return i;
			    }	
		}
		return -1;
	}
}