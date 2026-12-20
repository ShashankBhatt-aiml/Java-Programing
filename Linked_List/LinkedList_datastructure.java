package Linked_List;

class Linkedlist{
    Node head;
    Node tail;
    int size;

    void Add_at_Tail(int x){
        Node temp = new Node(x);
        if(tail==null){head=tail=temp;}     // in hare we can call Add_at_Head(), so it will add the node..
        else{
            tail.next = temp;                        // tail.next = new Node(x);
            tail = temp;                            // tail=tail.next;
        }
        size++;
    }

    void Add_at_head(int x){
        Node temp = new Node(x);
        if(head==null){head=tail=temp;}
        else{
            temp.next = head;
            head = temp;
        }
        size++;
    }

    void Delete_at_Head(){
        if(head==null){
            System.out.println("Empaty list!!!");    
            return;
        }
        head = head.next;
        if(head==null){tail=null;}
        size--;
    }

    void display(){
        if(head==null){return;}
        Node temp = head;
        while (temp!=null) {
            System.out.println(temp.val);
            temp = temp.next;
        }
    }
}

public class LinkedList_datastructure {
    public static void main(String[] args) {
        Linkedlist ll = new Linkedlist();
        ll.Add_at_Tail(10);
        ll.Add_at_Tail(20);
        ll.Add_at_Tail(30);
        ll.Add_at_Tail(40);
        ll.Add_at_Tail(50);

        ll.display();
        System.out.println("Size of LL is:- " + ll.size);
       
        System.out.println();
        
        ll.Add_at_head(5);
        ll.display();
        System.out.println("Size of LL is:- " + ll.size);
        
        System.out.println();
        
        ll.Delete_at_Head();
        ll.display();
        System.out.println("Size of LL is:- " + ll.size);
        
        System.out.println();


    }
    
}
