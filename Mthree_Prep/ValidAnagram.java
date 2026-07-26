package Mthree_Prep;

public class ValidAnagram {
    public static boolean validity(String s1,String s2){
        if(s1.length() != s2.length()) return false;
        int aplphabets[] = new int[26];
        for(int i=0;i<s1.length();i++){
            aplphabets[s1.charAt(i) - 'a']++;
        }
        for(int i=0;i<s2.length();i++){
            aplphabets[s2.charAt(i) - 'a']--;
            if(aplphabets[s2.charAt(i) - 'a'] < 0) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        String s1 = "anagram";
        String s2 = "nagardm";
        System.out.println(validity(s1, s2));
    }
}
