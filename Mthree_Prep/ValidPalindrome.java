package Mthree_Prep;

public class ValidPalindrome {
    public static boolean validity(String str){
        int start = 0;
        int last = str.length() - 1;
        while(start < last) {
            while(start < last && !Character.isLetterOrDigit(str.charAt(start))){
                start++;
            }
            while(start < last && !Character.isLetterOrDigit(str.charAt(last))){
                last--;
            }
            if(Character.toLowerCase(str.charAt(start)) != Character.toLowerCase(str.charAt(last))){
                return false;
            }
            start++;
            last--;
        }
        return true;
    }
    public static void main(String[] args) {
        String str = "A man             a plan a canal Panama";
        System.out.println(validity(str));
    }
}
