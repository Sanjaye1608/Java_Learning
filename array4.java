import java.util.*;
public class array4 {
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
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                if (i != j && arr[i][j]!=0) {
                    t = false;
                    break;
                }
            
            } 
            t=true;
        }
        if(t==true){
            System.out.print("Diagnol");

        }
        else{
            System.out.print("Not Diagnol");
        }

    }
}
