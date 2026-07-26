package Mthree_Prep;

public class reverseWords {
    public static String Reverse(String str){
        String words[] = str.trim().split(" ");
        int start = 0;
        int end = words.length - 1;
        while(start < end){
            String temp = words[start];
            words[start] = words[end];
            words[end] = temp;
            start++;
            end--;
        }

        return String.join(" ", words);
    }
    public static void main(String[] args) {
        String str = "Hello World from Java";
        System.out.println(Reverse(str));
    }
}
