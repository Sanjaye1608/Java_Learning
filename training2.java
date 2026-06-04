mport java.util.*;
class Main {
 public static void main(String[] args) {
 int num;
 int count=0;
 int sum=0;
 Scanner sc=new Scanner(System.in);
 System.out.print("Enter the number:");
 num = sc.nextInt();
 
 while(num!=0){
 int digit=num;
 digit=digit%10;
 sum+=digit;
 num=num/10;
 }
 System.out.print(sum);
 }
}
