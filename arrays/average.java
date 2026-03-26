package arrays;

public class average {
    public static double average(int[] arr){
        double sum=0;
        for(int n:arr){
            sum+=n;
        }
        double avg = (double) sum/arr.length;
        return avg;
    }

    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6};
        System.out.println(average(arr));
    }
}
