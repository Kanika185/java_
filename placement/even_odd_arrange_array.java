
public class even_odd_arrange_array {
    public static void main(String[] args) {
        int arr[]={3,8,5,12,7,6};
        int l=0;
        int r=arr.length-1;
        while (l<=r) {
            if(arr[l]%2==0){
                l++;
            }
            else if (arr[r]%2!=0) {
                r--;
            }
            else{
                int temp=arr[l];
                arr[l]=arr[r];
                arr[r]=temp;
                l++;
                r--;
            }
            
        }
        for(int i=0;i<arr.length;i++){
            
            System.out.print(arr[i]+" ");
        }
    }
}
