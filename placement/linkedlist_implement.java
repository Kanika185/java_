class Node{
    int data;
    Node next;
    Node(int data){
        this.data=data;
        this.next=null;
    }
}
public class linkedlist_implement {
    Node head;
    void display(){
        Node temp=head;
        while (temp!=null) {
            System.out.print(temp.data+"--->");
            temp=temp.next;
        }
    }
    public static void main(String[] args) {
        linkedlist_implement obj=new linkedlist_implement();
        obj.head=new Node(10);
        obj.head.next=new Node(20);
        obj.head.next.next=new Node(30);
        obj.display();   
    }
}
