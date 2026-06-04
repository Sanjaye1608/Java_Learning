class Main {
public static void main(String[] args) {
    int[] arr = {1,2,3,4,5,6,7,8,9,10};
    int tot = arr.length;
    int add = 0;

    for(int i = 0; i < tot; i++){
        add += arr[i];
    }

    int avg = add / tot;
    System.out.println("Average of an array: " + avg);
}
}

