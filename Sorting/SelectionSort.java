package Sorting;

public class SelectionSort {
    public static void main(String[] args) {
        int arr[] ={5,6,4,2,65,11,5,2,6,2,52,25};
        int n = arr.length;
        for(int i=0; i<n-1; i++){
            int min = Integer.MAX_VALUE;
            int idk=-1;
            for(int j=i; j<n; j++){
                if(arr[j]<min){
                    min =arr[j];
                    idk=j;
                }
            }
            int temp = arr[i];
            arr[i]=arr[idk];
            arr[idk]=temp;
        }
        for(int ele: arr){
            System.out.print(ele +" ");
        }
    }
}
