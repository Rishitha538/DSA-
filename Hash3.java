import java.util.HashMap;
class Hash3{
    public static void main(String[] args) {
        HashMap<Integer,Integer> map = new HashMap<>();
        map.put(101, 10);
        map.put(102, 20);
        map.put(103, 50);
        map.put(104, 30);
        map.put(105, 40);

        System.out.println(map.containsKey(109));

    }
}