import java.util.*;
public class array {
    public static void main(String[] args) {
        Scanner Sc =new Scanner(System.in);
        int n=Sc.nextInt();
        int arr[]=new int[n];
        System.out.println("The Array Elements are : ");
        for(int i=0;i<n;i++){
            arr[i]=Sc.nextInt();
            System.out.println(arr[i]);
        }
        Sc.close();
    }
    
}
