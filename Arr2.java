import java.util.Scanner;
class Arr2{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] nums = {1,5,3,4,5};
        int count=0;
        for(int i =0;i<nums.length;i++){
            if(nums[i]== 5){
              count++;
            }
        }
        System.out.println(count);
    }
}


