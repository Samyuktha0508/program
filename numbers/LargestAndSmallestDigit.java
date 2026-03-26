package numbers;

public class LargestAndSmallestDigit {
    public static void largestSmallest(int num){
        int largest = Integer.MIN_VALUE;
        int smallest = Integer.MAX_VALUE;
        while (num>0){
            int digit = num%10;
            if (digit>largest){
                largest=digit;
            }
            if (digit<smallest){
                smallest=digit;
            }
            num/=10;
        }
        System.out.println(largest + " " + smallest);
    }

    public static void main(String[] args) {
        largestSmallest(82468376);
    }
}
