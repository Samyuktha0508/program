package numbers;

public class Permutation {
    public static int fact(int num){
        int fact = 1;
        for (int i=1 ; i<=num ; i++){
            fact *= i;
        }
        return fact;
    }
    public static int permutation(int n , int r){
        return fact(n) / fact(n-r);
    }

    public static void main(String[] args) {
        System.out.println(permutation(6,4));
    }
}
