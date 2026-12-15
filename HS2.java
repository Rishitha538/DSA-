import java.util.HashSet;
class HS2{
    public static void main(String[] args) {
        int[] arr =  {1,2,2,3,3,4};
        HashSet<Integer> set = new HashSet<>();
         for(int nums : arr){
            set.add(nums);
         }
         System.out.println(set);
    }
}