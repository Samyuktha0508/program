package String;

public class ReverseWordsInAString {
    public static String reverseWords(String s){
        StringBuilder res = new StringBuilder();
        String word = "";
        for (int i=0 ; i<=s.length() ; i++){
            if (i<s.length() && s.charAt(i) != ' '){
                word += s.charAt(i);
            }else{
                res.insert(0,word+" ");
                word="";
            }
        }
        return res.toString();
    }

    public static void main(String[] args) {
        System.out.println(reverseWords("Hello world"));
    }
}
