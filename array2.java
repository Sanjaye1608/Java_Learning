import java.util.Arrays;
import java.util.*;

public class array2 {
    public static void main(String[] args){
        int[] arr={5,2,3,1,4};
        Arrays.sort(arr);
        int start = 0;
        int end= arr.length-1;
        while(start<end){
            System.out.print(arr[start]);
            System.out.print(arr[end]);
            start++;
            end--;
        }
        if(start == end){
            System.out.print(arr[start]);
        }

    }
}
