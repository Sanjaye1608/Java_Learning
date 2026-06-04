import java.util.*;
import java.io.*;
import java.math.*;

class large {

    public static void main(String args[]) {

        Scanner in = new Scanner(System.in);

        int N = in.nextInt();

        int[] M = new int[N];

        int large = 0;

        int i, j;

        for (i = 0; i < N; i++) {
            M[i] = in.nextInt();
        }

        for (i = 0; i < N; i++) {

            int count = 0;

            for (j = 1; j <= M[i]; j++) {

                if (M[i] % j == 0) {
                    count++;
                }
            }

            // prime number
            if (count == 2) {

                // largest prime
                if (large < M[i]) {
                    large = M[i];
                }
            }
        }

        System.out.println(large);
    }
}