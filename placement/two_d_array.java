import java.util.*;
public class two_d_array {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int r=sc.nextInt();
        int c=sc.nextInt();
        int arr[][]=new int[r][c];
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                arr[i][j]=sc.nextInt();
            }
        }
        System.out.println("The Arrray Elements are : \n");
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                System.out.print(arr[i][j]+" \n");
            }
        }
        
        
        for(int i=0;i<r;i++){
            int rowsum=0;
            for(int j=0;j<c;j++){
                rowsum+=arr[i][j];
                
            }
            System.out.println("sum of rows "+rowsum);
        }
        for(int j=0;j<c;j++){
            int colsum=0;
            for(int i=0;i<r;i++){
                colsum+=arr[i][j];
            }
            System.out.println("sum of column"+colsum);
        }
        sc.close();

    } 
}
