package numbers;

import static numbers.LCM_GCD.gcd;
import static numbers.LCM_GCD.lcm;

public class SumOfFractions {
    public static void sumOfFractions(int a , int b , int c, int d){
        int lcm = lcm(b,d);

        int num = a*(lcm/b) + c*(lcm/d);
        int den = lcm;

        int g = gcd(num,den);
        num/=g;
        den/=g;

        if (den==1){
            System.out.println(num);
        }else{
            System.out.println(num+"/"+den);
        }
    }

    public static void main(String[] args) {
        sumOfFractions(5,2,1,2);
    }
}
