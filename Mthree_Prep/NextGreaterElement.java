package Mthree_Prep;
import java.util.Arrays;
import java.util.Stack;
public class NextGreaterElement {
    public static int[] NGE(int nums[]){
        Stack<Integer> stack = new Stack<>();
        int ans[] = new int[nums.length];
        for(int i=nums.length - 1 ; i>=0 ;i--){
            while(!stack.isEmpty() && stack.peek() < nums[i]){
                stack.pop();
            }
            if(stack.isEmpty()){
                ans[i] = -1;
            }else {
                ans[i] = stack.peek();
            }
            stack.push(nums[i]);
        }
        return ans;
    }
    public static void main(String[] args) {
        int nums[] = {1,43,5,23,13,76,-2};
        System.out.println("Original -> "+Arrays.toString(nums));
        System.out.println("NGE -> "+Arrays.toString(NGE(nums)));
    }
}
