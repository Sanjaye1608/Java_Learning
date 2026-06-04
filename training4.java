mport java.util.*;
class Main {
 public static void main(String[] args) {
 int num;
 int sum=0;
 Scanner sc=new Scanner(System.in);
 num = sc.nextInt();
 for(int i=1;i<num;i++){
 if(num%i==0){
 sum+=i;
 }
 
 }
 System.out.print(sum);
 if(sum==num){
 System.out.print("True");
 }
 else{
 System.out.print("False");
 }
 }
}