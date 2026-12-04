public class MaxRange {
    public static void main(String[] args){
        int[] arr={1,10,20,15,25};
        System.out.println(maximum(arr));
        System.out.println(maxrange(arr,1,3));
    }
    static int maxrange(int[] arr,int start,int end){
        int maxVal=arr[0];
        for(int i=start;i<end;i++){
            if(maxVal<arr[i]){
                maxVal=arr[i];
            }
        }
        return maxVal;
    }
