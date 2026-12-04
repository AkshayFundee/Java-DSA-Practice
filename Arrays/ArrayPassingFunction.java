import java.util.Arrays;
import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        int[] nums={3,4,5,12}; // google file genarte
        System.out.println(Arrays.toString(nums)); // print
        change(nums);
        System.out.println(Arrays.toString(nums));
    }
     static void change(int[] arr){
        arr[0]=99;
    }
}
