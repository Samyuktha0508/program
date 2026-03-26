package arrays;

import java.util.Scanner;

public class searchAnElement {
    public static int search(int[] arr , int target){
        for (int n=0 ; n<arr.length ; n++){
            if (arr[n] == target){
                return n;
            }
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
        int target = sc.nextInt();

        System.out.println(search(arr,target));
    }
}
