import java.util.HashSet;
class MS1{
    public static void main(String[] args) {
        int[] arr1 = {1, 2, 3, 4, 5};
        int[] arr2 = {2, 4, 5, 9};
        HashSet<Integer> set = new HashSet<>();
        for(int num : arr1){
            set.add(num);
        }
        boolean isSubSet = true;
        for(int num : arr2){
            if(!set.contains(num)){
                isSubSet = false;
                break;
            }
        }
 System.out.println(isSubSet);
    }
}
