package arrays;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Scanner;

public class replaceByRank {
    public static int[] rank(int[] nums , int n){
        int[] temp = nums.clone();
        Arrays.sort(temp);

        HashMap<Integer,Integer> map = new HashMap<>();
        int rank = 1;
        for (int i=0 ; i<n ; i++){
            if(!map.containsKey(temp[i])){
                map.put(temp[i],rank++);
            }
        }

        int[] result = new int[n];
        for (int i=0 ; i<n ; i++){
            result[i] = map.get(nums[i]);
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i=0 ; i<n ; i++){
            arr[i] = sc.nextInt();
        }

        System.out.println(Arrays.toString(rank(arr,n)));
    }
}
