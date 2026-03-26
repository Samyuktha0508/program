package numbers;

public class SumOfDigits {
    public static int sumOfDigits(int num){
        while (num>10){
            int sum = 0;
            while (num>0){
                sum += num%10;
                num/=10;
            }
            num = sum;
        }
        return num;
    }
    public static int sumOfDigitsUsingDigitalRoot(int num){
        return 1 + (num - 1)%9;
    }

    public static void main(String[] args) {
        System.out.println(sumOfDigits(529));
        System.out.println(sumOfDigitsUsingDigitalRoot(529));
    }

}
