package arrays;

import java.util.Arrays;

public class IncreasingDecreasing {
    public static void increasingDecreasing(int[] arr){
        int mid = arr.length/2;
        Arrays.sort(arr);
        for (int i=0 ; i<mid ; i++){
            System.out.print(arr[i]+" ");
        }
        for (int i=arr.length-1 ; i>=mid ; i--){
            System.out.print(arr[i]+" ");
        }
    }

    public static void main(String[] args) {
        int[] arr = {4, 2, 8, 6, 15 ,5 ,9 ,20};
        increasingDecreasing(arr);
    }
}
