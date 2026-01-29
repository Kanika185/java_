class Node {  
    int data;
    Node next;
    Node(int data){
        this.data=data;
        this.next=null;
    }
}
class DetectLoop{
    static Node head;
    static void Loop(){
        Node slow=head;
        Node fast=head;
        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
            if(slow==fast){
                System.out.println("cycle detected");
                return;
            }
        }
        System.out.println(" no cycle detected");
    }
    public static void main(String[] args){
        head=new Node(10);
        Node second=new Node(20);
        Node third=new Node(30);
        Node fourth=new Node(40);
        head.next=second;
        second.next=third;
        third.next=fourth;
        fourth.next=second;
        Loop();
    }
}
