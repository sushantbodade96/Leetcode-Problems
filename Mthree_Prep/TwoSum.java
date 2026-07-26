package Mthree_Prep;
import java.util.*;

public class TwoSum {
    public static int[] Two_Sum(int nums[],int target){
        Map<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            int complement = target - nums[i];
            if(map.containsKey(complement)){
                return new int[]{map.get(complement),i};
            }
            map.put(nums[i],i);
        }
        return new int[]{};
    }

    public static void main(String args[]){
        int nums[] = {2,6,1,0,-9,4,1,21,43};
        System.out.print(Arrays.toString(Two_Sum(nums, -5)));
    }
}
