public class Main {
 public static void main(String[] args) {
 int[] arr = {50, 20, 30, 10, 40};
 int smallest = arr[0];
 int secondsmallest = Integer.MAX_VALUE;
 for (int i = 1; i < arr.length; i++) {
 int num = arr[i];
 if (num < smallest) {
 secondsmallest = smallest;
 smallest = num;
 } 
 else if (num > smallest && num < secondsmallest) {
 secondsmallest = num;
 }
 }
 System.out.println("Smallest: " + smallest);
 System.out.println("Second Smallest: " + secondsmallest);
 }
}