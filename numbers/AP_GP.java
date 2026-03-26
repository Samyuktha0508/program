package numbers;

import java.util.Scanner;

public class AP_GP {
    public static void arithmeticProgression(int n , int a , int d){
        for (int i=0 ; i<n ; i++){
            System.out.print(a+i*d + " ");
        }
    }
    public static int arithmeticProgressionSum(int n , int a , int d){
        return n * (2*a + (n-1)*d)/2;
    }

    public static void geometricProgression(int a,int r,int n){
        int term = a;
        for (int i=0 ; i<n ; i++){
            System.out.print(term+" ");
            term *= r;
        }
    }
    public static double geometricProgressionSum(int a , int r , int n){
        if(r==1) return a*n;
        return a*(Math.pow(r,n)-1)/(r-1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int a = sc.nextInt();
        int d = sc.nextInt();
        arithmeticProgression(n,a,d);
        System.out.println(arithmeticProgressionSum(n,a,d));
        int a1 = sc.nextInt();
        int r = sc.nextInt();
        int n1 = sc.nextInt();
        geometricProgression(a1,r,n1);
        System.out.println(geometricProgressionSum(a1,r,n1));
    }
}
