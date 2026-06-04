import java.util.*;
public class array7{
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
            for (int j = arr[i].length-1; j >= 0; j--
                
            ) {
    
                System.out.print(arr[j][i]);
            } 
            System.out.println(" ");

       }
    }
}

