package Mthree_Prep;
import java.util.*;
public class LongestComminPrefix {
    public static String LongestPrefix(String strs[]){
        if (strs == null || strs.length == 0) {
            return "";
        }
        int n = strs.length;
        StringBuilder prefix = new StringBuilder("");
        Arrays.sort(strs);
        String s1 = strs[0];
        String s2 = strs[n-1];
        for(int i=0;i<s1.length();i++){
            if(s1.charAt(i) != s2.charAt(i)){
                return prefix.toString();
            }
            prefix.append(s1.charAt(i));
        }
        return prefix.toString();
    }
    public static void main(String[] args) {
        String strs[] = {"flower","flow","flight"};
        System.out.println(LongestPrefix(strs));
    }
}
