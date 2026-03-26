package numbers;

public class abundantNumber {
    public static String isAbundant(int num){
        int sum = 0;
        for (int i=1 ; i<num ; i++){
            if (num%i==0){
                sum+=i;
            }
        }
        if (sum > num){
            return "Abundant Number";
        }else{
            return "NO";
        }
    }

    public static void main(String[] args) {
        System.out.println(isAbundant(18));
        System.out.println(isAbundant(21));
    }
}
