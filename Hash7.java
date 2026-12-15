import java.util.HashMap;
class Hash7{
  public static void main(String[] args) {
      HashMap<Character,Integer> map = new HashMap<>();
       map.put('b', 1);
       map.put('a', 2);
       map.put('n', 3);
       map.put('a', 4);
       map.put('n', 5);
       map.put('a', 6);
       System.out.println(map);
  }
}