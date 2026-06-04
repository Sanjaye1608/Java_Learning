import java.util.*;
public class array6{
    public static void main(String[] args) {
        int n, c;
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        c = sc.nextInt();
        boolean t = false;
        int[][] arr = new int[n][c];
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        for (int i = arr.length-1; i >=0; i--) {
            for (int j = 0; j < arr[i].length; j++) {
                System.out.print(arr[i][j]);
            
            } 
            System.out.println(" ");

       }
    }
}
