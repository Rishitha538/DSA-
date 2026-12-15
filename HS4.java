import java.util.HashSet;
class HS4{
 public static void main(String[] args) {
     HashSet<Integer> set = new HashSet<>();
     set.add(10);
     set.add(25);
     set.add(30);
     set.remove(25);
System.out.println(set);
 }
}