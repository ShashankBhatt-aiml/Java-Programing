package Linked_List;

//Class Node is already created in Linked_list.java file.
// No need to create class again; if the created class is in same package then, no needs to create it in every file...

public class Linked_List_Traversing {


    public static void display(Node head){
        Node temp = head;
        while(temp!=null){
            System.out.println(temp.val + " ");
            temp = temp.next;
        }
    }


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

        display(a);
    }
}