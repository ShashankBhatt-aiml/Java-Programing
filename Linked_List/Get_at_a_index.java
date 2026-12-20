package Linked_List;

//Class Node is already created in Linked_list.java file.

public class Get_at_a_index {
    private static int get(Node head, int idx){     //  Since temp = head, we are already at index 0 of the linked list.
        Node temp = head;                           //  So, to reach a particular index, we start moving from index 1 using temp.next.
        for(int i=1; i<=idx;i++){
            temp=temp.next;
        }
        return temp.val;

    }

    public static void main(String[] args) {
        Node a =new Node(10);
        Node b =new Node(20);
        Node c =new Node(30);
        Node d =new Node(40);
        Node e =new Node(50);

        a.next=b;
        b.next=c;
        c.next=d;
        d.next=e;

        System.out.println(get(a, 3));
    }
}
