import java.util.*;

public class prime
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter nth number: ");
        int n = sc.nextInt();
        int countPrime = 0;
        int num = 1;
        while(countPrime < n)
        {
            num++;
            int count = 0;
            for(int i = 1; i <= num; i++)
            {
                if(num % i == 0)
                {
                    count++;
                }
            }
            if(count == 2)
            {
                countPrime++;
            }
        }
        System.out.println("Nth Prime Number is: " + num);
    }
}