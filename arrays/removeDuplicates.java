package arrays;

import java.util.HashSet;

public class removeDuplicates {
    public static void removeDuplicate(int[] nums) {
        HashSet<Integer> seen = new HashSet<>();

        for(int n:nums) {
                seen.add(n);
        }

        for (int n : seen){
            System.out.print(n +" ");
        }
    }

    public static void main(String[] args) {
        int[] arr = {0,1,1,1,2,3,2,3,3,4,5,4,5};
        removeDuplicate(arr);
    }
}
