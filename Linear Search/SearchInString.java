import java.util.Arrays;

public class SearchInStrings {
    public static void main(String[] args){
           String str="Akshay";
           char target='s';
           System.out.println(search(str,target));
           System.out.println(Arrays.toString(str.toCharArray()));

    }
    static boolean search1(String str,char target){
        for(char ch:str.toCharArray()){
            if(target==ch){
                return true;
            }
        }
        return false;
    }
    static boolean search(String str,char target){
        for(int i=0; i<str.length(); i++){
           if(target==str.charAt(i)){
                return true;
           }
        }
        return false;
    }
}
