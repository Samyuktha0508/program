package String;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class MaxRepeatedWord {
    public static String maxWord(String s){
        String word = "";
        String result = "";
        int max = 0;
        for (int i=0 ; i<=s.length() ; i++){
            if (i<s.length() && s.charAt(i) != ' '){
                word += s.charAt(i);
            }else {
                Map<Character, Integer> map = new HashMap<>();
                int localMax = 0;
                for (char c : word.toCharArray()) {
                    map.put(c, map.getOrDefault(c, 0) + 1);
                    localMax = Math.max(localMax, map.get(c));
                }
                if (localMax > max) {
                    max = localMax;
                    result = word;
                }
                word = "";
            }
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        System.out.println(maxWord(str));
    }
}
