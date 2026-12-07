package OOPs;

class MyarrayList { // user defined data structure
    int arr[];;
    int idk = 0;
    int size = 0;

    MyarrayList(int capacity) {
        arr = new int[capacity];
    }

    void add(int ele) {
        if (idk == arr.length) { // arr is full
            int[] arr2 = new int[arr.length * 2];
            for (int i = 0; i < arr.length; i++) {
                arr2[i] = arr[i];
            }
            arr = arr2;
        }
        arr[idk++] = ele;
        size++;
    }

    int capacity() {
        return arr.length;
    }

    void display() {
        for (int i = 0; i < size; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    int get(int i) {
        if (i < 0 || i >= size) {
            System.out.println("Error: Index out of bounds");
            return -1;
        }
        return arr[i];
    }

    void set(int i, int ele) {
        if (i < 0 || i >= size) {
            System.out.println("Error: Index out of bounds");
            return;
        }
        arr[i] = ele;
    }

    void remove() {
        if (size == 0) {
            System.out.println("Error: Array is empty");
            return;
        }
        idk--;
        size--;
    }

    int remove(int i) {
        if (i < 0 || i >= size) {
            System.out.println("Error: Index out of bounds");
            return -1;
        }
        int remove = arr[i];
        for (int j = i; j < size - 1; j++) {
            arr[j] = arr[j + 1];
        }
        idk--;
        size--;
        return remove;
    }

    void insert(int ele) {
        if (size == arr.length) {
            int[] arr2 = new int[arr.length == 0 ? 1 : arr.length * 2];
            arr = arr2;
        }
        for (int i = size; i > 0; i--) {
            arr[i] = arr[i - 1];
        }
        arr[0] = ele;
        size++;
        idk++;
    }

    void insert(int i, int ele) {
        if (i < 0 || i > size) {
            System.out.println("Invalid index!");
            return;
        }
        if (size == arr.length) {
            int[] arr2 = new int[arr.length == 0 ? 1 : arr.length * 2];
            arr = arr2;
        }
        for (int j = size; j > i; j--) {
            arr[j] = arr[j - 1];
        }
        arr[i] = ele;
        size++;
        idk++;
    }
}

public class OwnArrayList {
    public static void main(String[] args) {
        MyarrayList list = new MyarrayList(5);
        System.out.println("Adding elements:");
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);
        list.display();
        System.out.println("Capacity: " + list.capacity());
        System.out.println("Element at index 2: " + list.get(2));
        list.set(1, 25);
        System.out.println("After updating index 1:");
        list.display();
        list.remove();
        System.out.println("After removing last element:");
        list.display();
        System.out.println("Removed element: " +list.remove(1));
        list.display();
        list.insert(5);
        System.out.println("After inserting 5 at beginning:");
        list.display();
        list.insert(2, 15);
        System.out.println("After inserting 15 at index 2:");
        list.display();
        System.out.println("Final Capacity: " + list.capacity());
    }
}
