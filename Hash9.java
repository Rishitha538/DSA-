import java.util.HashMap;
class Hash9{
    public static void main(String[] args) {
        int[] arr = {2,2,4,3,4,2};
    HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0; i<arr.length;i++){
            map.put(arr[i],map.getOrDefault(arr[i], 0)+1); 
        }
        int maxNum = arr[0];
        int maxFre = 0;
        for(int num : map.keySet()){
            if(map.get(num)> maxFre){
                maxFre = map.get(num);
                maxNum = num;
            }
        }

        System.out.println(maxNum);
    }
}