package arrays;

import java.util.Arrays;

public class RotateArray {
    public static void reverse(int[] arr,int start , int end){
        while (start<end){
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }
    public static int[] rotateLeft(int[] arr,int k){
        reverse(arr, 0,k-1);
        reverse(arr,k,arr.length-1);
        reverse(arr,0,arr.length-1);
        return arr;
    }
    public static int[] rotateRight(int[] arr,int k){
        k=k%arr.length; //if k>n
        reverse(arr, 0,arr.length-1);
        reverse(arr,0,k-1);
        reverse(arr,k,arr.length-1);
        return arr;
    }

    public static void main(String[] args) {
        int[] array = {1, 2, 3, 4, 5};
        System.out.println(Arrays.toString(rotateLeft(array,2)));

        int[] array2 = {1, 2, 3, 4, 5};
        System.out.println(Arrays.toString(rotateRight(array2,2)));
    }
}
