package String;

public class RemoveCharacters {
    public static void removeCharacters(String s){
        StringBuilder res = new StringBuilder();
        for (int i=0 ; i<s.length() ; i++){
            char ch = s.charAt(i);
            if ((ch >= 'a' && ch <='z') || (ch >='A' && ch<='Z')){
                res.append(ch);
            }
        }
        System.out.println(res);
    }

    public static void main(String[] args) {
        removeCharacters("dfyg3gtr79yi*vh&^%$");
    }

}
