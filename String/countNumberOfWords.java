package String;

import java.util.Scanner;

public class countNumberOfWords {
    public static int countWords(String str){
        String[] arr = str.split("\\s+");
        return arr.length;
    }
    public static int countWordsWithoutSplit(String str){
        int count = 0;
        for (int i=0 ; i<str.length() ; i++){
            if (str.charAt(i) != ' ' && (i==0 || str.charAt(i-1) == ' ')){
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        System.out.println(countWords(s));
        System.out.println(countWordsWithoutSplit(s));
    }
}
