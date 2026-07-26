package Mthree_Prep;
import java.util.*;
public class GroupAnagrams {
    public static List<List<String>> Groups(String strings[]){
        Map<String,List<String>> map = new HashMap<>();
        for(String word : strings){
           char[] ch = word.toCharArray();
           Arrays.sort(ch);
           map.putIfAbsent(new String(ch),new ArrayList<>());
           map.get(new String(ch)).add(word);
        }

        return new ArrayList<>(map.values());
    }
    public static void main(String[] args) {
        String strings[] = {"eat","tea","tan","ate","nat","bat"};
        System.out.println(Groups(strings));
    }
}
