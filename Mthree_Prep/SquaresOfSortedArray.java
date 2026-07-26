package Mthree_Prep;
import java.util.*;
public class SquaresOfSortedArray {
    public static int[] squares(int nums[]){
        int head = 0;
        int tail = nums.length -1;
        int ans[] = new int[nums.length];
        for(int i=0;i<nums.length;i++){
            nums[i] *= nums[i];
        }
        for(int i=nums.length-1 ; i>=0 ; i--){
            if(nums[head] < nums[tail]){
                ans[i] = nums[tail];
                tail--;
            }else {
                ans[i] = nums[head];
                head++;
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        int nums[] = {-4,-2,0,1,4,7};
        System.out.println(Arrays.toString(squares(nums)));
    }
}
