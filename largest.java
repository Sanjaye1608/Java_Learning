class Main {
 public static void main(String[] args) {
 int[] arr = {2, 1, 4, 5, 6, 10};
 int largest = 0;
 for (int i = 1; i < arr.length; i++) {
 if (arr[i] > arr[largest]) {
 largest = i;
 }
 }
 System.out.println("Largest element: " + arr[largest]);
 }
}