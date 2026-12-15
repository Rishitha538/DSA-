import java.util.HashMap;
class Hash10{
    public static void main(String[] args) {
        int[] arr = {2, 7, 4, 9};
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i= 0; i < arr.length; i++) {
            map.put(arr[i], arr[i]);
        }
        System.out.println(map.containsKey(10));
    }
}