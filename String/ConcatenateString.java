package String;

import java.util.Scanner;

public class ConcatenateString {
    public static String concatenate(String s1 , String s2){
        s1 += s2;
        return s1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s1 = sc.nextLine();
        String s2 = sc.nextLine();
        System.out.println(concatenate(s1,s2));
    }
}
