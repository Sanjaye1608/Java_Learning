mport java.util.*;
class Main {
 public static void main(String[] args) {
 int num;
 Scanner sc=new Scanner(System.in);
 num =sc.nextInt();
 int largest=0;
 while(num!=0){
 int digits = num;
 digits = num%10;
 if(digits>largest){
 largest=digits;
 }
 num=num/10;
 }
 System.out.print(largest);
 }
}
