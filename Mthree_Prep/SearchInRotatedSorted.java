package Mthree_Prep;

public class SearchInRotatedSorted {
    public static int Search(int nums[],int target){
        int mid=-1;
        int left = 0;
        int right = nums.length - 1;
        while(left <= right){
            mid = left + (right - left)/2;
            if(nums[mid] == target) return mid;

            if(nums[left] <= nums[mid]){
                if(target < nums[mid] && target >= nums[left] ){
                    right = mid -1;
                }else left = mid + 1;
            }else {
                if(target > nums[mid] && target <= nums[right]){
                    left = mid + 1;
                }else right = mid - 1;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        int[] arr = {4,5,6,7,0,1,2};
        System.out.println(Search(arr, 0));
    }
}
