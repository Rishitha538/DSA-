import java.util.HashSet;
class MS2{
    public static void main(String[] args) {
        int [] arr = {4, 2, 7, 2, 5, 4};
        HashSet<Integer> set = new HashSet<>();
        for(int num : arr){
            if(set.contains(num)){
                System.out.println(num);
                break;
            }
        set.add(num);
        }
    }
}