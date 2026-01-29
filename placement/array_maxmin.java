public class array_maxmin {
    public static void main(String[] args) {
        int arr[]={5,6,3,7,8,9};
        int max=arr[0];
        int min=arr[0];
        for(int i=0;i<arr.length;i++){
            if(arr[i]>max){
                max=arr[i];
            }
            if(arr[i]<min){
                min=arr[i];
            }
        }
        System.out.println("min is : "+min);
        System.out.println("max is : "+max);
    }
}
