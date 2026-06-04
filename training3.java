import java.util.*;
class Main {
 public static void main(String[] args) {
 int num;
 int count=0;
 Scanner sc=new Scanner(System.in);
 num = sc.nextInt();
 while(num!=0){
 int digit=num;
 digit=digit%10;
 count++;
 num=num/10;
 }
 System.out.print(count);
 }
}
