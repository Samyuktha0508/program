package String;

import java.util.HashMap;
import java.util.Map;

public class PrintDuplicates {
    public static void duplicates(String s){
        Map<Character,Integer> freq = new HashMap<>();
        for (char ch : s.toCharArray()){
            freq.put(ch , freq.getOrDefault(ch,0)+1);
        }
        for (Map.Entry<Character,Integer> entry : freq.entrySet()){
            if (entry.getValue() > 1){
                System.out.print(entry.getKey() +":"+ entry.getValue() +" ");
            }
        }
    }

    public static void main(String[] args) {
        duplicates("arirang");
    }
}
