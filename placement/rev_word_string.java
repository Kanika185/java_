public class rev_word_string {
    public static void main(String[]args){
        String s="Java is Good";
        String arr[]=s.split(" ");
        int r=arr.length-1;
        int l=0;
        while(l<r){
            String temp=arr[l];
            arr[l]=arr[r];
            arr[r]=temp;
            l++;
            r--;
        }
        for (int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }    
}
