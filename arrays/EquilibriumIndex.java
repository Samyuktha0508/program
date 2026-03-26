package arrays;

import java.util.Scanner;

public class EquilibriumIndex {
    public static int findEquilibriumIndex(int[] arr){
        int totalSum = 0;
        int leftSum = 0;
        for (int i=0 ; i<arr.length; i++){
            totalSum+=arr[i];
        }
        for (int i=0 ; i<arr.length ; i++){
            totalSum -=arr[i];
            if (totalSum == leftSum){
                return i;
            }
            leftSum += arr[i];
        }
        return -1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i=0 ; i<n ; i++){
            arr[i] = sc.nextInt();
        }

        System.out.println(findEquilibriumIndex(arr));
    }
}
