package arrays;

public class largestAndSmallest {
    public static int smallest(int[] arr){
        int smallest = arr[0];
        for(int n : arr){
            if (smallest>n){
                smallest=n;
            }
        }
        return smallest;
    }
    public static int largest(int[] arr){
        int largest = arr[0];
        for(int n : arr){
            if (largest<n){
                largest=n;
            }
        }
        return largest;
    }
    public static void main(String[] args){
        int[] arr = {1,4,3,9,6,5};
        System.out.println(smallest(arr));
        System.out.println(largest(arr));
    }
}
