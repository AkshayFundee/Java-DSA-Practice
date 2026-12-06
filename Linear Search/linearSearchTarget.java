public class TargetPracticeCode {
    private static Object Integer;

    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50, 60, 70};
        int Target = 10;
        int ans = linearSearch(arr, Target);
        boolean ans1 = linearSearch1(arr, Target);
        int ans2 = linearSearch2(arr, Target);
        System.out.println(ans);
        System.out.println(ans1);
        System.out.println(ans2);

    }

    static int linearSearch(int[] arr, int Target) {

        if (arr.length == 0) {
            return -1;
        }
        for (int index = 0; index < arr.length; index++) {
            int element = arr[index];
            if (element == Target) {
                return index;
            }
        }
        return -1;

    }

    static boolean linearSearch1(int[] arr, int Target) {

        if (arr.length == 0) {
            return false;
        }
        for (int element : arr) {
            if (element == Target) {
                return true;
            }
        }
        return false;
    }

    static int linearSearch2(int[] arr, int target) {
        if (arr.length == 0) {
            return -1;
        }

        for (int element : arr) {
            if (element == target) {
                return element;
            }
        }
           return -1;

    }
}
