public class object_declaration {
    int age;
    String name;
     void display(){
        System.out.print(age+" "+name);}
    public static void main(String[] args) {
        object_declaration obj=new object_declaration();
        obj.age=22;
        obj.name="Vijay";
        obj.display();

    }
}