package numbers;

import java.util.Scanner;

public class armstrongNumber {
    public static void armstrong(int num){
        int temp=num;
        int sum = 0;
        int n=String.valueOf(num).length();
        while(num>0){
            int digit=n%10;

            int power = 1;
            for (int i=0; i<n ; i++){
                power*=digit;
            }

            sum+=power;
            num/=10;
        }

        System.out.println(sum);
        if (temp == sum){
            System.out.println("Armstrong");
        }else{
            System.out.println("Not Armstrong");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        armstrong(n);
    }
}
