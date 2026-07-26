package Mthree_Prep;
import java.util.Arrays;
public class MoveZeroesToEnd {

    public static void swap(int i,int j,int nums[]){
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
    public static int[] Move_To_End(int nums[]){
        int j=0;
        while(j < nums.length && nums[j] != 0){
            j++;
        }
        if(j < nums.length){
            for(int i = j+1 ; i<nums.length ; i++){
                if(nums[i] != 0){
                    swap(i,j,nums);
                    j++;
                }
            }
        }
        return nums;
    }

    public static void main(String[] args) {
        int nums[] = {0,1,0,3,12};
        System.out.print(Arrays.toString(Move_To_End(nums)));
    }

}
