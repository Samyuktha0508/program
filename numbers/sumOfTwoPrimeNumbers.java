package numbers;

public class sumOfTwoPrimeNumbers {
    public static boolean isPrime(int n){
        if(n < 2) return false;

        for(int i = 2; i * i <= n; i++){
            if(n % i == 0) return false;
        }
        return true;
    }
    public static boolean sum(int n){
        for (int i=2 ; i< n ; i++){
            if (isPrime(i) && isPrime(n-i)){
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        System.out.println(sum(74));
    }
}
