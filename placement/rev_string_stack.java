import java.util.*;
public class rev_string_stack {
    public static void main(String[] args) {
        Stack<Character>s=new Stack<>();
        String str = "Java";
        String rev = "";
        for(int i=0 ; i<str.length() ; i++){
            char ch=str.charAt(i);
            s.push(ch);
        }
        for(int i=0;i<str.length();i++){
            rev = rev + s.pop();

        }
        System.out.println("Reverse of String: " + rev);
    }
}
