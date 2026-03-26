package arrays;

import java.util.Arrays;

public class findingRepeatedNumbers {
    public static void repeatingNumbers(int[] arr){
        Arrays.sort(arr);
        for(int i=0 ; i<arr.length-1 ; i++){
            if (arr[i] == arr[i+1]){
                System.out.print(arr[i]+" ");
                while(i<arr.length && arr[i] == arr[i+1]){
                    i++;
                }
            }
        }
    }

    public static void main(String[] args) {
        int[] arr ={1,2,1,2,1,3,4,3,4,5,6,7};
        repeatingNumbers(arr);
    }
}
