package arrays;

import java.util.Arrays;

public class insertingElements {
    public static int[] insertAtBeginning(int[] arr , int a){
        int[] newArr = new int[arr.length+1];
        newArr[0] = a;
        for (int i=0 ; i<arr.length ; i++){
            newArr[i+1] = arr[i];
        }
        return newArr;
    }
    public static int[] insertAtEnd(int[] arr , int a){
        int[] newArr = new int[arr.length+1];
        for (int i=0 ; i<arr.length ; i++){
            newArr[i]=arr[i];
        }
        newArr[arr.length]=a;
        return newArr;
    }
    public static int[] insert(int[] arr , int val , int pos){
        int[] newArr = new int[arr.length+1];
        for (int i=0 ; i<pos ; i++){
            newArr[i] = arr[i];
        }
        newArr[pos] = val;
        for (int i=pos ; i<arr.length ; i++){
            newArr[i+1] = arr[i];
        }
        return newArr;
    }

    public static void main(String[] args) {
        int[] arr = {12,13,14,16,17};
        arr = insertAtBeginning(arr,11);
        arr = insertAtEnd(arr,18);
        arr = insert(arr,15,4);
        System.out.println(Arrays.toString(arr));
    }
}
