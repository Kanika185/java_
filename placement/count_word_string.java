import java.util.Scanner;

public class count_word_string {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        int count=1;
        for(int i=0;i<s.length()-1;i++){
            if(s.charAt(i)==' '){
                count=count+1;
    

            }
        }
        System.out.println(count);
        sc.close();

    }
}
