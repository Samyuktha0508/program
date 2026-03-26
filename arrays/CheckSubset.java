package arrays;

import java.util.Scanner;
import java.util.HashSet;

public class CheckSubset {
    public static String isSubset(int[] arr1 , int[] arr2){
        HashSet<Integer> set = new HashSet<>();

        for(int i=0 ; i<arr2.length ; i++){
            set.add(arr2[i]);
        }

        for (int i=0 ; i<arr1.length ; i++){
            if(!set.contains(arr1[i])){
                return "not a subset";
            }
        }
        return "subset";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr1 = new int[n];

        for (int i=0 ; i<n ; i++){
            arr1[i] = sc.nextInt();
        }

        int m = sc.nextInt();
        int[] arr2 = new int[m];

        for (int i=0 ; i<m ; i++){
            arr2[i] = sc.nextInt();
        }

        System.out.println(isSubset(arr1,arr2));
    }
}
