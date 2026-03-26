package String;

public class RemoveSpaces {
    public static String removeSpace(String s){
        String res = "";
        for (int i=0 ; i<s.length() ; i++){
            if (s.charAt(i) != ' '){
                res += s.charAt(i);
            }
        }
        return res;
    }

    public static void main(String[] args) {
        System.out.println(removeSpace("sam yuk tha"));
    }
}
