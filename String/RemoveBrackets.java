package String;

public class RemoveBrackets {
    public static void removeBrackets(String s){
        StringBuilder res = new StringBuilder();
        for (int i=0 ; i<s.length() ; i++){
            char ch = s.charAt(i);
            if ("()".indexOf(ch) == -1){
                res.append(ch);
            }
        }
        System.out.println(res);
    }

    public static void main(String[] args) {
        removeBrackets("a+((b-c)+d)");
    }
}
