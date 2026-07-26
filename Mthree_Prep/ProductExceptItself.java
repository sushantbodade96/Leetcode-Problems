//Return an array where each element is the product of all elements except itself. Without division
package Mthree_Prep;

public class ProductExceptItself {
    public static int[] product(int nums[]){
        int n = nums.length;
        int ans[] = new int[n];
        ans[0] = 1;
        for(int i=1;i<n;i++){
            ans[i] = nums[i-1] * ans[i-1];
        }
        int suffix = 1;
        for(int i=n-2 ; i>=0;i--){
            suffix = suffix * nums[i+1];
            ans[i] = ans[i] * suffix;
        }
        return ans;
    }
    public static void main(String[] args) {
        int nums[] = {1,2,3,4};
        int ans[] = product(nums);
        for(int i=0;i<ans.length;i++){
            System.out.print(ans[i] + " ");
        }
    }
}
