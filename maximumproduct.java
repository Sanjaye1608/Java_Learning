import java.util.*;
class Main {
 public static void main(String[] args) {
 int[] arr = {2, 3, 4, -3, 2};
 int[] result = new int[arr.length];
 ArrayList<Integer> list=new ArrayList<>();
 for (int i = 0; i < arr.length; i++) {
 int product = 1;
 for (int j = i; j < arr.length; j++) {
 product *= arr[j];
 }
 result[i] = product;
 }
 for (int i = 0; i < result.length; i++) {
 list.add(result[i]);
 
 }
 System.out.print(Collections.max(list));
 }
}
