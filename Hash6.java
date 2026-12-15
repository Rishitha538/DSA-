import java.util.HashMap;
class Hash6{
    public static void main(String[] args) {
    HashMap<Integer,Integer> map = new HashMap<>();
         map.put(1, 10);
         map.put(2, 20);
         map.put(3, 30);
     map.remove(2, 10);
     System.out.println(map);
    }
}