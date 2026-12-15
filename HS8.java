import java.util.HashSet;
class HS8{
 public static void main(String[] args) {
    int[] arr = {1, 2, 3, 4, 5};
    int l1 = arr.length;
    System.out.println(l1);
    HashSet<Integer> set = new HashSet<>();
     for(int nums : arr){
        set.add(nums);
     }
     int l2 = set.size();
System.out.println(l2);
              if(l1 == l2){
     System.out.println("true");
              }
              else{
                System.out.println("false");
              }
 }
}