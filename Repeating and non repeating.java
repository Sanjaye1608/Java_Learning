import java.util.Scanner;
import java.util.HashMap;
class Main {
 public static void main(String[] args) {
 int[] arr={2,1,6,3,5,3,7,4,8,6,2};
 HashMap<Integer,Integer> map= new HashMap<>();
 for(int i=0;i<arr.length;i++){
 if(map.containsKey(arr[i])){
 map.put(arr[i],map.get(arr[i])+1);
 }
 else{
 map.put(arr[i],1);
 }
 }
 int a=1;
 System.out.print("Repeating Elements: ");
 for(int key : map.keySet()){
 if(map.get(key) > a){
 System.out.print(key + " ");
 }
 }
 System.out.print("\n");
 System.out.print("Non Repeating Elements: ");
 for(int key : map.keySet()){
 if(map.get(key) == a){
 System.out.print(key + " ");
 }
