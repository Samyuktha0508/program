package String;

import java.util.HashSet;

public class RemoveCharactersFromFirstString {
    public static String remove(String s1,String s2){
        HashSet<Character> set = new HashSet<>();
        for (char ch : s2.toCharArray()){
            set.add(ch);
        }
        StringBuilder res = new StringBuilder();
        for (char ch : s1.toCharArray()){
            if (!set.contains(ch)){
                res.append(ch);
            }
        }
        return res.toString();
    }

    public static void main(String[] args) {
        System.out.println(remove("abcdefg","dcg"));
    }
}
