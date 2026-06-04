import java.util.*;

public class array3 {
    public static void main(String[] args){
        int[] arr={3,4,1,6,7,8};
        int[] result=new int[arr.length-1];
        int i,j=0;
        for(i=0;i<arr.length-1;i++){
                result[j]=arr[i]+arr[i+1];
                j++;
                
            }
            System.out.print(Arrays.toString(result));
        }

    }
    

