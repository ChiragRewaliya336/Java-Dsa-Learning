package Linked_List;
class Node {
    int data;
    Node next;
    Node(){}
    Node(int data) {
        this.data = data;
    }
}
class Linkedlist{
    Node head;
    Node tail;
    int size;
    void addAtTail(int val){
        Node temp = new Node(val);
        if(tail==null) head = tail = temp;
        tail.next = temp;
        tail = temp;
        size++;
    }
    void addAtFront(int val){
        Node temp = new Node(val);
        if(head == null) head = tail = temp;
        temp.next = head;
        head = temp;
        size++;
    }
    void insert(int val , int idk){
        if(idk<0 || idk>size){
            System.out.println("Invalid index");
            return;
        }
        if(idk==0) addAtFront(val);
        else if (idk == size ) addAtTail(val);
        else{
            Node temp = head;
            for(int i=1; i<idk; i++){
                temp = temp.next;
            }
            Node t = new Node(val);
            t.next = temp.next;
            temp.next = t;
            size++;
        }
    }
    void deleteAthead(){
        if(tail == null) return ;
        head = head.next;
        if(head == null ) tail = null;
        size--;
    }
    void display(){
        if(head == null ) return;
        Node temp = head;
        while(temp != null){
            System.out.print(temp.data +" ");
            temp = temp.next;
        }
    }
    int length(){
        if(head == null) return 0;
        Node temp = head;
        int len =0;
        while(temp != null){
            len++;
            temp = temp.next;
        }
        return len;
    }
    void search(int x){
        Node temp = head;
        if(head == null){
            System.out.println("Linked list is empty");
            return;
        }
        while(temp != null){
            if(temp.data == x){
                System.out.println("Yes the node "+ x +" is exists in linked list.");
                return;
            }
            temp = temp.next;
        }
        System.out.println("Not exist.");
    }
}
public class LinkedListdataStructure {
    public static void main(String[] args) {
        Linkedlist ll = new Linkedlist();
        ll.addAtTail(10);
        ll.addAtTail(20); 
        ll.addAtTail(30);
        ll.addAtTail(40);
        ll.display(); System.out.println();
        ll.addAtFront(50);
        ll.display(); System.out.println();
        ll.deleteAthead();
        ll.display(); System.out.println();
        System.out.println(ll.length());
        ll.search(50);
        ll.insert(45, 2); ll.display();
    }
}
