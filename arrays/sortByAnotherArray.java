package arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Scanner;

public class sortByAnotherArray {
    public static ArrayList<Integer> sort(int[] arr1,int[] arr2){
        ArrayList<Integer> result = new ArrayList<>();
        boolean[] used = new boolean[arr1.length];

        for (int i=0 ; i<arr2.length ; i++){
            for (int j=0 ; j<arr1.length ; j++){
                if (arr1[j] == arr2[i] ){
                    result.add(arr1[j]);
                    used[j] = true;
                }
            }
        }

        ArrayList<Integer> remaining = new ArrayList<>();
        for (int i = 0 ; i<arr1.length ; i++){
            if (!used[i]){
                remaining.add(arr1[i]);
            }
        }

        Collections.sort(remaining);
        result.addAll(remaining);

        return result;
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

        ArrayList<Integer> ans = sort(arr1,arr2);

        for (int i=0 ; i<ans.size() ; i++){
            System.out.print(ans.get(i) + " ");
        }

    }
}
