package Mthree_Prep;

public class BinarySearch {
    public static int Search(int nums[],int target){
        int left = 0;
        int right = nums.length - 1;
        int mid = -1;
        while(left <= right){
            mid = left + (right - left)/2;
            if(nums[mid] < target){
                left = mid+1;
            }else if(nums[mid] > target){
                right = mid-1;
            }else return mid;
        }
        return mid;
    }
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,6,8,10,14,15};
        System.out.println(Search(arr, 4));
    }
}
