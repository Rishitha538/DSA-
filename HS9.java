import java.util.HashSet;
class HS9{
 public static void main(String[] args) {
    int[] arr ={4, 2, 4, 1, 2, 5, 1};
     HashSet<Integer> set = new HashSet<>();
     for(int nums : arr){
        set.add(nums);
     }
System.out.println(set);
 }
}