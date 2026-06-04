import java.util.*;
public class table{
    public static void main(String[] args){
        int num;
        System.out.print("Enter the number:");
        Scanner sc =new Scanner(System.in);
        num=sc.nextInt();
        for (int i=1;i<11;i++){
            System.out.print(i*num);
        }
    }
}