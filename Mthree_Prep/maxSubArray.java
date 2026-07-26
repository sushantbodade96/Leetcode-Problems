package Mthree_Prep;
public class maxSubArray {
    public static int MaxSumSubArray(int nums[]){
        int sum = 0;
        int maxSum = Integer.MIN_VALUE;

        for(int i=0;i<nums.length;i++){
            sum = sum + nums[i];
            if(sum < 0) {
                sum = 0;
            }
            maxSum = Math.max(sum,maxSum);
        }
        return maxSum;
    }
    public static void main(String[] args) {
        int nums[] = {-2,1,-3,4,-1,2,1,-5,4};
        System.out.println(MaxSumSubArray(nums));
    }
}
