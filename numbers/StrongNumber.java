package numbers;

public class StrongNumber {
    public static void strongNumber(int num){
        int sum=0;
        int temp = num;
        while (temp > 0){
            int digit = temp%10;
            int fact=1;
            for (int i=1 ; i<=digit;i++){
                fact *= i;
            }
            sum+=fact;
            temp/=10;
        }
        if (num == sum){
            System.out.println("Strong Number");
        }else{
            System.out.println("No");
        }
    }

    public static void main(String[] args) {
        strongNumber(145);
    }
}
