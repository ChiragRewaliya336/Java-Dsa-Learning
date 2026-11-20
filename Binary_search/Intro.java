package Binary_search;

public class Intro {
    public  static int binary(int[] arr,int target){
        int n = arr.length;
        int i=0;
        int j = arr.length-1;
        while (i<=j) {
            int mid = (i+j)/2;
            if(arr[mid]==target) return mid;
            else if(arr[mid]>target){
                j=mid-1;
            }
            else{
                i=mid+1;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7,8,9,10};
        System.out.println(binary(arr, 5));
    }
}
