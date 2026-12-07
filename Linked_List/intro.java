package Linked_List;

public class intro {
    public static void main(String[] args) {
        Node a = new Node(); a.data=10;
        Node b = new Node(20);
        Node c = new Node(30);
        Node d = new Node(40);
        System.out.print(a.next + " ");
        a.next = b;
        b.next = c;
        c.next = d;
        System.out.print(a.data + " ");
        System.out.print(b.data + " ");
        System.out.print(c.next.data + " ");
        System.out.print(d.data + " ");
    }
}
