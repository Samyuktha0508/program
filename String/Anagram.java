package String;

import java.util.Arrays;

public class Anagram {
    public static boolean isAnagram(String s,String t){
        if (s.length() != t.length()) return false;

        int[] freq = new int[26];

        s = s.toLowerCase();
        t = t.toLowerCase();

        for (int i=0 ; i<s.length() ; i++){
            freq[s.charAt(i)-'a']++;
        }
        for (int i=0 ; i<t.length() ; i++){
            freq[t.charAt(i)-'a']--;
        }
        for (int i=0 ; i<26 ; i++){
            if (freq[i] != 0){
                return false;
            }
        }
        return true;
    }
    public static boolean isAnagramUsingArray(String s,String t){
        char[] s1 = s.toLowerCase().toCharArray();
        char[] t1 = t.toLowerCase().toCharArray();

        Arrays.sort(s1);
        Arrays.sort(t1);

        return Arrays.equals(s1,t1);
    }

    public static void main(String[] args) {
        if(isAnagramUsingArray("sil$ent","list$en")){
            System.out.println("anagram");
        }else{
            System.out.println("Not a anagram");
        }
    }
}
