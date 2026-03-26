package arrays;

import java.util.Arrays;

public class median {
    public static void median(int[] arr){
        Arrays.sort(arr);
        if (arr.length % 2==0){
            System.out.println(((double) arr[(arr.length/2)-1] + arr[arr.length/2] )/2);
        }else{
            System.out.println(arr[arr.length/2]);
        }
    }

    public static void main(String[] args) {
        int[] arr1= {1,2,3,4};
        int[] arr2={1,2,3,4,5};
        median(arr1);
        median(arr2);
    }
}
