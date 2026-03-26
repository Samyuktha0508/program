package String;

public class RemoveVowels {
    public static String removeVowels(String s){
        String res = "";
        for (int i=0 ; i<s.length() ; i++){
            char ch = s.charAt(i);
            if ("aeiouAEIOU".indexOf(ch) == -1){
                res += ch;
            }
        }
        return res;
    }

    public static void main(String[] args) {
        System.out.println(removeVowels("Samyuktha"));
    }
}
