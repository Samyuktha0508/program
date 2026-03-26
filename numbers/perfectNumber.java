package numbers;

import java.util.Scanner;

public class perfectNumber {
    public static void perfectNum(int num){
        int sum = 0;
        for (int i=1 ; i<=num/2 ; i++){
            if (num % i == 0){
                sum +=i;
            }
        }
        if(sum == num){
            System.out.println("Perfect Number");
        }else{
            System.out.println("Not Perfect Number");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        perfectNum(n);
    }
}
