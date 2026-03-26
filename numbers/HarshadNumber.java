package numbers;

import java.util.Scanner;

public class HarshadNumber {
    public static boolean isHarshadNumber(int num){
        int n=num;
        int sum = 0;
        while (num>0){
            sum += num%10;
            num/=10;
        }
        return   n % sum == 0 ;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        HarshadNumber harshad = new HarshadNumber();
        if (harshad.isHarshadNumber(n)){
            System.out.println("Harshad Number");
        }else{
            System.out.println("No");
        }
    }
}
