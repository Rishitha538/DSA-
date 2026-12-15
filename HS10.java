import java.util.HashSet;

class HS10{
public static void main(String[] args) {
    int count = 0;
    int[] arr1 = {1, 2, 3, 4, 5};
    int[] arr2 = {2, 4, 6, 8};
    HashSet<Integer> set = new HashSet<>();
    for( int num: arr1){
        set.add(num);
    }
    for(int num : arr2){
        if(set.contains(num)){
            count++;
        }
    }
    System.out.println(count);
}
}