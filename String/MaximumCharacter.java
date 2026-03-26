package String;

import java.util.HashMap;
import java.util.Map;

public class MaximumCharacter {
    public static char maxChar(String s){
        Map<Character,Integer> map = new HashMap<>();
        for (char c : s.toCharArray()){
            map.put(c,map.getOrDefault(c,0)+1);
        }
        int maxFreq = 0;
        char maxChar = ' ';
        for (char c : s.toCharArray()){
            if (map.get(c) > maxFreq){
                maxFreq = map.get(c);
                maxChar = c;
            }
        }
        return maxChar;
    }

    public static void main(String[] args) {
        System.out.println(maxChar("Hello"));
    }
}
