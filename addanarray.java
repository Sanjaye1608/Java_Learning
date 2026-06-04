mport java.util.Arrays;
import java.util.*;
import java.util.Scanner;
class Main {
 public static void main(String[] args) {
 int[] arr={2,1,6,3,5,3,7,4,8,6,2};
 Set<Integer> set=new TreeSet<>();
 for(int i=0;i<arr.length;i++){ 
 set.add(arr[i]);
 }
 Scanner s=new Scanner(System.in);
 System.out.print("Enter the element to add: ");
 int n=s.nextInt();
 int i;
 int[] newarr=new int[n];
 for(i=0;i<n;i++){
 newarr[i]=s.nextInt();
 set.add(newarr[i]);
 }
 
 int[] result = new int[set.size()];
 int index = 0;
 for (int num : set) {
 result[index++] = num;
 }
 System.out.println(Arrays.toString(result));
 }
}
