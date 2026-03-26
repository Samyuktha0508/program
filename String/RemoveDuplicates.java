package String;

import java.util.HashSet;

public class RemoveDuplicates {
    public static String removeDuplicate(String s){
        String res = "";
        for (int i=0 ; i<s.length() ; i++){
            if (res.indexOf(s.charAt(i)) == -1){
                res += s.charAt(i);
            }
        }
        return res;
    }
    public static String removeDuplicatesUsingHashSet(String s){
        StringBuilder res = new StringBuilder();
        HashSet<Character> set = new HashSet<>();

        for (char c : s.toCharArray()){
            if (!set.contains(c)){
                set.add(c);
                res.append(c);
            }
        }
        return res.toString();
    }

    public static void main(String[] args) {
        System.out.println(removeDuplicatesUsingHashSet("gotohell"));
    }
}
