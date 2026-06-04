import java.util.*;
import java.util.Arrays;


public class array {
    public static void main(String[] args) {
        int n;
        Scanner sc=new Scanner(System.in);
        n=sc.nextInt();
        int i;
        int[] arr= new int[n];
        int[] result=new int[n];
        for(i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        int start=0;
        int end=arr.length-1;
        while(start<end){
            int temp=arr[start];
            arr[start]=arr[end];
            arr[end]=temp;
            start++;
            end--;


        }
        for(i=0;i<arr.length;i++){
            arr[i]=result[i];
            if(arr[i]==result[i]){
                System.out.print("palindrome");
            }
            else{
                System.out.print("not palindrome");
            }
        }
        

        
    

    }
}
