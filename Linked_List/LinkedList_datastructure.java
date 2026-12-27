package Linked_List;

class Node{
    int val;
    Node next;

    Node(int val){
        this.val=val;
    }
}

class Linkedlist{
    Node head;
    Node tail;
    int size;

    void Add_at_Tail(int x){
        Node temp = new Node(x);
        if(tail==null){head=tail=temp;}     // in hare we can call Add_at_Head(), so it will add the node..
        else{
            tail.next = temp;
            tail = temp;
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
            System.out.println("Empty list!!!");    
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

    int search(int x){      // this fuction is for searching a perticular value in a list, not to search idx.
        Node temp = head;
        int idx = 0;

        while(temp!=null){
        if(temp.val == x){return idx;}
        temp = temp.next;
        idx++;
        } 
        return -1;
    }

    void insert(int val,int idx){
        if(idx<0 || idx>size){
            System.out.println("Invalid Index!!!");
        }
        else if(idx==0){Add_at_head(idx);}
        else if(idx==size){Add_at_Tail(idx);}
        else{
            Node temp = head;
            for(int i=1;i<=idx-1;i++){
                temp=temp.next;
            }
            Node t = new Node(val);
            t.next = temp.next;
            temp.next=t;
            size++;
        }
    }

    void delete(int idx){
        if(idx<0 || idx>=size){
            System.out.println("Invalid Index!!!");
            return;
        }
        if(idx==0){
            Delete_at_Head();
            return;
        }
        Node temp = head;
        for(int i=1;i<=idx-1;i++){
            temp=temp.next;
        }
        temp.next=temp.next.next;
        if(idx == size-1){tail=temp;}   //we are deleting tail.
        size--;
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
        
        System.out.println( ll.search(50));
        
        System.out.println();
        
        ll.insert(45,2);
        ll.display();
        
        System.out.println();

    }
    
}
