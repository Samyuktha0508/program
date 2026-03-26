package arrays;

import java.util.Arrays;

public class IncreasingAndDecreasingOrder {
    public static int[] increasingOrder(int[] arr){
        for (int i=0 ; i< arr.length ; i++){
            for (int j=i+1 ; j<arr.length ; j++) {
                if (arr[i] > arr[j]) {
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }
        return arr;
    }

    public static int[] decreasingOrder(int[] arr){
        for (int i=0 ; i< arr.length ; i++){
            for (int j=i+1 ; j<arr.length ; j++) {
                if (arr[i] < arr[j]) {
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }
        return arr;
    }

    public static void main(String[] args) {
        int[] arr = {8, 7, 1, 6, 5, 9};
        System.out.println(Arrays.toString(increasingOrder(arr)));
        System.out.println(Arrays.toString(decreasingOrder(arr)));
    }
}
