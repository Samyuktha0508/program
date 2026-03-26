package String;

import java.util.Scanner;

public class Palindrome {
    public static void palindrome(String s){
        String rev = "";
        for (int i=s.length()-1 ; i>=0 ; i--){
            rev += s.charAt(i);
        }
        if (rev.equals(s)){
            System.out.println("Palindrome");
        }else{
            System.out.println("Not a palindrome");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        palindrome(s);
    }
}
