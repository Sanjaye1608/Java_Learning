mport java.util.Scanner;
class Main {
 public static void main(String[] args) {
 int[] arr = {2,3,8,9,4,6,5,7,0};
 int left = 0;
 int right = arr.length - 1;
 while (left < right) {
 int temp = arr[left];
 arr[left] = arr[right];
 arr[right] = temp;
 left++;
 right--;
 }
 for (int i = 0; i < arr.length; i++) {
 System.out.print(arr[i] + " ");
 }
 Scanner s = new Scanner(System.in);
 System.out.println("Enter the kth element: ");
 int k = s.nextInt();
 k = k % arr.length;
 left = 0;
 right = k - 1;
 while (left < right) {
 int temp = arr[left];
 arr[left] = arr[right];
 arr[right] = temp;
 left++;}