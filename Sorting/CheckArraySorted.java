package Sorting;

public class CheckArraySorted {

    public static boolean check(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] > arr[i + 1]) {
                return false;  
            }
        }
        return true;
    }

    public static void main(String[] args) {
        int arr[] = {1, 5, 4, 6, 8, 2, 1};
        int nums[] = {1, 2, 3, 4, 5, 6, 7};
        System.out.println(check(arr));
        System.out.println(check(nums));
    }
}