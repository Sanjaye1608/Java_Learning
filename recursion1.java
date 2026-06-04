public class recursion1 {
        static int sum(int[] arr, int i) {
            if (i >= arr.length) {
                return 0;
            }
            return arr[i] + sum(arr, i+ 1);
        }

        public static void main(String[] args){
            int[] n={5,2,4,6,1,3};
            System.out.println(sum(n, 0));
        }
    }

