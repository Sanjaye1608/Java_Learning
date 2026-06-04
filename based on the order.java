public static void main(String[] args) {
 int[] arr = {10, 5, 20, 5, 15, 10, 30, 25, 20, 15};
 int[] order = {20, 10, 5,7};
 TreeMap<Integer,Integer> map=new TreeMap<>();
 for(int i=0;i<arr.length;i++){
 if(map.containsKey(arr[i])){
 map.put(arr[i],map.get(arr[i])+1);
 }
 else{
 map.put(arr[i],1);
 }
 }
 for(int i=0;i<order.length;i++){
 if(map.containsKey(order[i])){
 int count=map.get(order[i]);
 for(int j=0;j<count;j++){
 System.out.print(order[i] + " ");
 }
 map.remove(order[i]);
 }
 }
 for(int key:map.keySet()){
 int count=map.get(key);
 for(int i=0;i<count;i++){
 System.out.print(key + " ");
 }
 }