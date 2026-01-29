class Node{
    int data;
    Node head;
    Node tail;
    Node next;
    Node(int data){
        this.data=data;
        this.head=null;
        this.tail=null;
    }
}
public class circularLL {
    Node head=null;
    Node tail=null;
    void insert(int data){
        Node newNode=new Node(data);
        if(head==null){
            head=newNode;
            tail=newNode;
            tail.next=head;
        }
        tail.next=newNode;
        tail=newNode;
        tail.next=head;
    }
    void display(){
        Node temp=head;
        if(temp!=null){
            do {
                System.out.print(temp.data+"-->");
                temp=temp.next;   
            } while (temp!=head);    
        }
        System.out.print("null");
    }
    public static void main(String[] args) {
        circularLL obj=new circularLL();
        obj.insert(10);
        obj.insert(20);
        obj.insert(30);
        obj.insert(40);
        obj.display(); 
    }
}