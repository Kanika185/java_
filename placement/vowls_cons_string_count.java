import java.util.Scanner;

public class vowls_cons_string_count {
    public static void main(String[] args) {
         Scanner sc=new Scanner(System.in);
         String s=sc.nextLine();
         int vow=0;
         int con=0;
         s=s.toLowerCase();
         for(int i=0;i<=s.length()-1;i++){
            char ch=s.charAt(i);
            if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'){
                vow++;
            }
            else{
                con++;
            }
         }
         System.out.println(vow);
         System.out.println(con);
         sc.close();

    }
}
