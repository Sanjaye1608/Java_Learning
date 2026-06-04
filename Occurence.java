import java.util.HashMap;
class Main {
 public static void main(String[] args) {
 int[] arr={1,2,3,2,4,3,6,7,3,4,7};
 HashMap<Integer,Integer> map=new HashMap<>();
 for(int i=0;i<arr.length-1;i++){
 if(map.containsKey(arr[i])){
 map.put(arr[i],map.get(arr[i])+1);
 }
 else{
 map.put(arr[i],1);
 }
 }
 System.out.print(map);
 }
}