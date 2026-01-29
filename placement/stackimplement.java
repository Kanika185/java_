class Stackimplement {
    int stack[];
    int top=-1;
    int size=5;
    Stackimplement(int size){
        this.size=size;
        stack= new int[size];
    }

void Push(int value){
    if(top==size-1){
        System.out.println("stack overflow");
        return;
    }
    stack[++top]=value;
    
}
void Pop(){
    if(top==-1){
        System.out.println("stack underflow");
        return;
    }
    System.out.println(stack[top--]);
}
void Peek(){
    if(top==-1){
        System.out.println("stack underflow");
        return;
    }
    System.out.println(stack[top]);
}

    public static void main(String[] args) {
        Stackimplement s=new Stackimplement(5);
        s.Push(1);
        s.Push(2);
        s.Push(3);
        s.Push(4);
        s.Push(5);
        s.Pop();
        s.Peek();

    }

}
