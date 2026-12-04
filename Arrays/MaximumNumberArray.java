public class MaxNoArray {
    public static void main(String[] args){
        int[] arr={1,10,20,15,25};
        System.out.println(maximum(arr));
    }
    static int maximum(int[] arr){
        int maxVal=arr[0];
        for(int i=1;i<arr.length;i++){
           if(maxVal<arr[i]){
               maxVal=arr[i];
           }
        }
        return maxVal;
    }
}
