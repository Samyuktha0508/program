package numbers;

public class PowerOfNumber {
    public static double power(int num , int power){
        return Math.pow(num,power);
    }

    public static void main(String[] args) {
        System.out.println(power(2,5));
    }
}
