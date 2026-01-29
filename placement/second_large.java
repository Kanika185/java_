import java.util.*;
public class second_large {
    public static void main(String[] args) {
        int arr[]={1,5,7,3,6,9};
        int n=arr.length;
        Arrays.sort(arr);
        System.out.println(arr[n-2]);
    }
}
