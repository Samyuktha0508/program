package arrays;

public class sumOfElements {
    public static int sum(int[] arr){
        int sum = 0;
        for (int n:arr){
            sum+=n;
        }
        return sum;
    }

    public static void main(String[] args) {
        int[] arr = {1,9,8,2,7,3,1};
        System.out.println(sum(arr));
    }
}
