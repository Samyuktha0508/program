package String;

public class CapitalizeWords {
    public static String capitalize(String s){
        StringBuilder res = new StringBuilder();
        int n = s.length();
        for (int i=0 ; i<n ; i++){
            if (i==0 || s.charAt(i-1) == ' '){
                res.append(Character.toUpperCase(s.charAt(i)));
            }else if(i==n-1 || s.charAt(i+1) == ' '){
                res.append(Character.toUpperCase(s.charAt(i)));
            }else{
                res.append(s.charAt(i));
            }
        }
        return res.toString();
    }

    public static void main(String[] args) {
        System.out.println(capitalize("thala for a reason"));
    }
}
