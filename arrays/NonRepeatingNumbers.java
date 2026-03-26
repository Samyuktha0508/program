package arrays;

import java.util.*;

public class NonRepeatingNumbers{
    public static void nonrepeating(int[] nums){

        for (int i=0 ; i<nums.length; i++){
            int count = 0;
            for (int j=0; j<nums.length ; j++){
                if (nums[i] == nums[j]){
                      count++;
                }
            }
            if (count == 1){
                System.out.print(nums[i] + " ");
            }
        }
    }

    public static void main(String[] args) {
        int[] arr = {1,1,2,1,3,2,4};
        nonrepeating(arr);
    }
}