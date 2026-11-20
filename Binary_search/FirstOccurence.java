package Binary_search;

public class FirstOccurence {
    public  static int first(int[] arr, int target){
        int n= arr.length;
        int ans=-1;
        int lo=0;
        int hi =n-1;
        while(lo<=hi){
            int mid= (lo+hi)/2;
            if(arr[mid]==target){
                ans=mid;
                hi=mid-1;
            }
            else if (arr[mid]>target) {
                hi = mid-1;
            }
            else{
                lo= mid+1;
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        int arr[] ={1,1,1,1,1,2,2,2,4,4,5,5,5};
        System.out.println(first(arr, 5));
    }
}
