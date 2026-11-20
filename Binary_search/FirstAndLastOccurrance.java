package Binary_search;

import java.util.ArrayList;
import java.util.List;

public class FirstAndLastOccurrance {

    public static ArrayList<Integer> find(int arr[], int x) {
        int n = arr.length;
        ArrayList<Integer> list = new ArrayList<>(List.of(-1, -1));

        int first = -1;
        int lo = 0;
        int hi = n - 1;
        while (lo <= hi) {
            int mid = (lo + hi) / 2;
            if (arr[mid] == x) {
                first = mid; 
                hi = mid - 1; 
            } else if (arr[mid] > x) {
                hi = mid - 1;
            } else {
                lo = mid + 1; 
            }
        }
        if (first != -1) list.set(0, first);

        lo = 0;
        hi = n - 1;
        int last = -1;
        while (lo <= hi) {
            int mid = (lo + hi) / 2;
            if (arr[mid] == x) {
                last = mid; 
                lo = mid + 1;
            } else if (arr[mid] > x) {
                hi = mid - 1;
            } else {
                lo = mid + 1; // Fixed: changed 'low' to 'lo'
            }
        }
        if (last != -1) list.set(1, last); 
        return list;
    }

    public static void main(String[] args) {
        int arr[] = {1, 3, 5, 5, 5, 5, 67, 123, 125};
        int target = 5;
        
        ArrayList<Integer> result = find(arr, target);
        System.out.println("First and Last index of " + target + " is: " + result);
    }
}
