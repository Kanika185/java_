import java.util.Scanner;

public class unifor_matrix {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int n=sc.nextInt();
        
        int arr[][]=new int[n][n];
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                arr[i][j]=sc.nextInt();
            }
        }
        int odd=0;
        int even=0;
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(arr[i][j]%2==0){
                    even=1;

                }
                else{
                    odd=1;
                }
            }
        }
        if(odd==1&&even==1){
            System.out.println("NO");
        }
        else{
            System.out.println("YES");
        }
        sc.close();
    }
}
