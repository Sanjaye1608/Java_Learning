import java.util.*;

public class sum{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        int sum=0;
        int add=0;
        while(num!=0){
            int digit=num;
            digit=digit%10;
            sum+=digit;
            num=num/10;

        }
        
        while(sum!=0){
            int sums=sum;
            sums=sums%10;
            add+=sums;
            sum=sum/10;

        }
        System.out.print(add);
    }
}