package arrays;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Scanner;

public class sortByFrequency {
    public static void sortByFreq(int[] nums , int n){
        HashMap<Integer,Integer> map = new HashMap<>();
        for (int i=0 ; i<n ; i++){
            map.put(nums[i] , map.getOrDefault(nums[i],0)+1);
        }

        ArrayList<Integer> list = new ArrayList<>();
        for (int num:map.keySet()){
            list.add(num);
        }

        Collections.sort(list , (a, b) ->{
            if(map.get(a) != map.get(b)){
                return map.get(b) - map.get(a);
            }else{
                return a-b;
            }
        });

        for(int num:list){
            int freq = map.get(num);
            while(freq > 0){
                System.out.print(num + " ");
                freq--;
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i=0 ; i<n ; i++){
            arr[i] = sc.nextInt();
        }

        sortByFreq(arr,n);
    }
}
