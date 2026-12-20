package Linked_List;

public class Display_With_Recursion {
    public static void display(Node head) {
        if(head==null){return;}
        System.out.println(head.val + " ");
        display(head.next);
    }

    public static void display_rev_order(Node head) {   //will print in reversed order, beacuse calling first(line 12) and doing later(line 13)
        if(head==null){return;}
        display_rev_order(head.next);
        System.out.println(head.val + " ");
    }

    public static void main(String[] args) {
        Node a = new Node(10);
        Node b = new Node(20);
        Node c = new Node(30);
        Node d = new Node(40);
        Node e = new Node(50);

        a.next=b;
        b.next=c;
        c.next=d;
        d.next=e;

        display(a);

        System.out.println("\nReversed order:- ");
        display_rev_order(a);
    }

}
