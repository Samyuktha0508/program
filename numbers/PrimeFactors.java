package numbers;

public class PrimeFactors {
    public static void primeFactors(int num){
        for (int i=2 ; i<num ; i++){
            if (num%i == 0){
                boolean isPrime = true;
                for (int j=2 ; j<i ; j++){
                    if (i%j == 0){
                        isPrime = false;
                    }
                }
                if (isPrime){
                    System.out.print(i +" ");
                }
            }
        }
    }

    public static void main(String[] args) {
        primeFactors(60);
    }
}
