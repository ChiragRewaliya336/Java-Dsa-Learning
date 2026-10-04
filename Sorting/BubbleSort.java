package Sorting;

public class BubbleSort {
    public static void reverseBubbleSort(int[] arr){
        int n = arr.length;
        // for(int i=0; i<n-1; i++){
        //     for(int j=1; j<n-i; j++){
        //         if(arr[j]>arr[j-1]){
        //             int temp =arr[j];
        //             arr[j]= arr[j-1];
        //             arr[j-1] = temp;
        //         }
        //     }
        // }
        // for(int ele: arr){
        //     System.out.print(ele+" ");
        // }
        for (int j = 0; j < n - 1; j++) {
            boolean isSorted = true;
                for (int i = 0; i < n - 1 - j; i++) { // subtract i for optimal;
                    if (arr[i] < arr[i + 1]) {
                        int temp = arr[i];
                        arr[i] = arr[i + 1];
                        arr[i + 1] = temp;
                        isSorted = false;
                    }
                }
                if (isSorted==true) {
                    break;
                }
        }
        for (int ele : arr) {
            System.out.print(ele + " ");
        }
    }
    public static void main(String[] args) {
        // In this  program I used isSorted variable is used for check that the array is sorted for decreasng TC
        int[] arr = { 145, 543, 532, 32, 32 };
        int n = arr.length;
        for (int j = 0; j < n - 1; j++) {
            boolean isSorted = true;
                for (int i = 0; i < n - 1 - j; i++) { // subtract i for optimal;
                    if (arr[i] > arr[i + 1]) {
                        int temp = arr[i];
                        arr[i] = arr[i + 1];
                        arr[i + 1] = temp;
                        isSorted = false;
                    }
                }
                if (isSorted==true) {
                    break;
                }
        }
        for (int ele : arr) {
            System.out.print(ele + " ");
        }
        System.out.println();
        reverseBubbleSort(arr);
        
    }
}
