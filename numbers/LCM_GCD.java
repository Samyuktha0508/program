package numbers;

public class LCM_GCD {
    public static int gcd(int a,int b){
        while (b!=0){
            int c = a%b;
            a=b;
            b=c;
        }
        return a;
    }
    public static int lcm(int a,int b){
        return (a*b) / gcd(a,b);
    }
    public static int gcdOfAnArray(int[] arr){
        int res = arr[0];
        for (int i=1 ; i<arr.length ; i++){
            res = gcd(res,arr[i]);
        }
        return res;
    }
    public static String isCoPrime(int a,int b){
        if (gcd(a,b) == 1){
            return "Co-Prime";
        }
        return "NO";
    }

    public static void main(String[] args) {
        System.out.println(gcd(9,12));
        System.out.println(lcm(4,8));
        int[] arr = {12,18,24};
        System.out.println(gcdOfAnArray(arr));
        System.out.println(isCoPrime(5,3));
    }
}
