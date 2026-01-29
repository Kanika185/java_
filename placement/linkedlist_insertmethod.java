class Node{
    int data;
    Node next;
    Node(int data){
        this.data=data;
        this.next=null;
    }
}
public class linkedlist_insertmethod {
    Node head;
    void insert(int data){
        Node newNode=new Node(data);
        if(head==null){
            head=newNode;
            return;
        }
        Node temp=head;
        while(temp.next!=null){
            temp=temp.next;
        }
        temp.next=newNode;
    }
    void display(){
        Node temp=head;
        while (temp!=null) {
            System.out.print(temp.data+"--->");
            temp=temp.next;
        }
        System.out.println("Null");
    }
    public static void main(String[] args) {
        linkedlist_insertmethod obj=new linkedlist_insertmethod();
        obj.insert(10);
        obj.insert(20);
        obj.insert(30);
        obj.insert(40);
        obj.display();   
    }
}