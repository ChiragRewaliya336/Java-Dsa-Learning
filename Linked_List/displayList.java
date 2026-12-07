package Linked_List;

public class displayList {
    public static void display(Node head){
        Node temp = head;
        while(temp!=null){
            System.out.print(temp.data +" ");
            temp = temp.next;
        }
        System.out.println();
    }
    public static void displayRec(Node head){
        if(head == null) return;
        System.out.print(head.data +" ");
        displayRec(head.next);
    }
    public static void displayRecRev(Node head){
        if(head == null) return;
        displayRecRev(head.next);
        System.out.print(head.data +" ");
    }
    public static int get(Node head , int idk){
        Node temp = head;
        for(int i =1; i<=idk; i++){
            temp = temp.next;
        }
        return temp.data;
    }
    public static void main(String[] args) {
        Node a = new Node(); a.data=10;
        Node b = new Node(20);
        Node c = new Node(30);
        Node d = new Node(40);
        a.next = b;
        b.next = c;
        c.next = d;
        // display(a);
        // displayRec(a); System.out.println();
        // displayRecRev(a);
        System.out.println(get(a, 2));
    }
}
