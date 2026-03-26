package String;

public class ChangeCase {
    public static String changeCase(String s){
        StringBuilder res = new StringBuilder();
        for (int i=0 ; i<s.length() ; i++){
            char ch = s.charAt(i);
            if (ch >='a' && ch<='z'){
                res.append(Character.toUpperCase(ch));
            }else{
                res.append(Character.toLowerCase(ch));
            }
        }
        return res.toString();
    }

    public static void main(String[] args) {
        System.out.println(changeCase("SamYUktha"));
    }
}
