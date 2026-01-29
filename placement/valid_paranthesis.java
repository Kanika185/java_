import java.util.Stack;
public class valid_paranthesis {
    public static void main(String[] args) {
        String str="{}(])[";
        Stack<Character>s=new Stack<>();
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            if(ch=='['||ch=='{'||ch=='('){
                s.push(ch);
            }
            else{
                if(s.isEmpty()){
                    System.out.println("Invalid");
                    return;
                }
                char top=s.pop();
                if((ch==')'&&top!='(')||(ch=='}'&&top!='{')||(ch==']'&&top!='[')){
                    System.out.println("Invalid");
                    return;
                }
            }
              
        }
        if(s.isEmpty()){
                System.out.println("valid");
            }
            else{
                System.out.println("invalid");
            }
    }
}
