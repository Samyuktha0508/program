package String;

public class SubstringPosition {
    public static int find(String s1,String s2){
        return s1.indexOf(s2);
    }

    public static void main(String[] args) {
        System.out.println(find("takeuforward", "forward"));
    }
}
