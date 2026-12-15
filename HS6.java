import java.util.HashSet;
class HS6{
 public static void main(String[] args) {
    int[] arr = {5, 8, 2, 5, 9};
    int l1 = arr.length;
    System.out.println(l1);
    HashSet<Integer> set = new HashSet<>();
     for(int nums : arr){
        set.add(nums);
     }
     int l2 = set.size();
System.out.println(l2);
              if(l1 != l2){
     System.out.println("true");
              }
              else{
                System.out.println("false");
              }
 }
}

/*import java.util.HashSet;

class HS6 {
    public static void main(String[] args) {
        int[] arr = {5, 8, 2, 5, 9};

        HashSet<Integer> set = new HashSet<>();

        for (int nums : arr) {
            if (!set.add(nums)) {
                System.out.println("true");
                return;
            }
        }

        System.out.println("false");
    }
}*/




