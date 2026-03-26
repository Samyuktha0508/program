package numbers;

import java.util.Scanner;

public class palindrome {
    public static String palindromeNumber(int n){
        int temp = n;
        int rev = 0;
        while (temp>0){
            rev = rev*10 + temp%10;
            temp /= 10;
        }
        if (rev == n){
            return "palindrome number";
        }else{
            return "not a palindrome number";
        }
    }
    public static void palindromeInRange(int start , int end){
        for (int i=start ; i<=end ; i++){
            int temp = i;
            int rev = 0;
            while (temp>0){
                rev = rev*10 + temp%10;
                temp /= 10;
            }
            if(rev == i){
                System.out.print(i+" ");
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
//        int n = sc.nextInt();
//        System.out.println(palindromeNumber(n));
        int start = sc.nextInt();
        int end = sc.nextInt();

        palindromeInRange(start,end);
    }
}
