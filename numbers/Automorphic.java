package numbers;

import java.util.Scanner;

public class Automorphic {
    public static boolean isAutomorphic(int num){
        int sqr = num*num;
        while (num>0){
            if (num%10 != sqr%10){
                return false;
            }
            num/=10;
            sqr/=10;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        Automorphic obj = new Automorphic();
        if(obj.isAutomorphic(n)){
            System.out.println("Automorphic");
        }else{
            System.out.println("No");
        }
    }
}
