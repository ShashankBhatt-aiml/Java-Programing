package Linked_List;

class Node{
    int val;       //some uses daata, some uses val.
    Node next;

    Node(int val){
        this.val=val;
    }
}

public class Linked_list {
    public static void main(String[] args){
        Node a = new Node(10);
        Node b = new Node(20);
        Node c = new Node(30);
        Node d = new Node(40);
        Node e = new Node(50);

        a.next=b;
        b.next=c;
        c.next=d;
        d.next=e;

        System.out.println(a);
        System.out.println(a.next.next);
        System.out.println("Value of Node c is :- " + a.next.next.val);
    }
    
}
