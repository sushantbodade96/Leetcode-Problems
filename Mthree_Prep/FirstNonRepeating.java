package Mthree_Prep;
import java.util.HashMap;
import java.util.Map;
public class FirstNonRepeating {
    public static int FirstUnique(String str){
        Map<Character,Integer> map = new HashMap<>();
        for(int i=0;i<str.length();i++){
            map.put(str.charAt(i),map.getOrDefault(str.charAt(i),0)+1);
        }
        for(int i=0;i<str.length();i++){
            if(map.get(str.charAt(i)) == 1){
                return i;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        String str = "leetcolde";
        System.out.print("\nindex of first unique character is : "+FirstUnique(str));
    }
}
