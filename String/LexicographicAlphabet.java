package String;

public class LexicographicAlphabet {
    public static String nextAlphabet(String s){
        StringBuilder res = new StringBuilder();
        for (char ch : s.toCharArray()){
            if(ch == 'z'){
                res.append('a');
            }else{
                res.append((char)(ch + 1));
            }
        }
        return res.toString();
    }

    public static void main(String[] args) {
        System.out.println(nextAlphabet("zkdjbfjo"));
    }
}
