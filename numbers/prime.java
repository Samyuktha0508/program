package numbers;

import java.util.Scanner;

public class prime {
    public static void primeOrNot(int num){
        if (num<=1){
            System.out.println("Not Prime");
            return;
        }
        boolean isPrime = true;
        for (int i=2 ; i<=num/2 ; i++){
            if (num % i == 0){
                isPrime = false;
                break;
            }
        }
        if (isPrime){
            System.out.println("Prime");
        }else{
            System.out.println("Not Prime");
        }
    }
    public static void primeNumbersInRange(int start , int end){
        for (int i=start ; i<=end ; i++){
            if (i <= 1) continue;

            boolean isPrime = true;

            for (int j = 2; j <= i/2; j++){
                if (i % j == 0){
                    isPrime = false;
                    break;
                }
            }

            if (isPrime){
                System.out.print(i + " ");
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
//        int num = sc.nextInt();
//        primeOrNot(num);
        int start = sc.nextInt();
        int end = sc.nextInt();
        primeNumbersInRange(start,end);
    }
}
