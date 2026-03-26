package numbers;

public class SumOfNumbers {
    public static int sum(int a,int l){
        int sum=0;
        for (int i=a ; i<=l ; i++){
            sum += i;
        }
        return sum;
    }

    public static void main(String[] args) {
        System.out.println(sum(2,7));
    }
}
