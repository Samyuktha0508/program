import java.util.Arrays;

public class Sorting {
    public static int[] bubbleSort(int[] arr){
        for (int i=0 ; i<arr.length-1 ; i++){
            for (int j=0 ; j< arr.length-i-1 ; j++){
                if (arr[j] > arr[j+1]){
                    swap(arr,j,j+1);
                }
            }
        }
        return arr;
    }
    public static int[] selectionSort(int[] arr){
        for (int i=0 ; i<arr.length-1 ; i++){
            int minIndex = i;
            for (int j=i+1 ; j<arr.length ; j++){
                if (arr[j] < arr[minIndex]){
                    minIndex = j;
                }
            }
            swap(arr,i,minIndex);
        }
        return arr;
    }
    public static int[] insertionSort(int[] arr){
        for (int i=1 ; i<arr.length ; i++){
            int key = arr[i];
            int j = i-1;

            while (j>=0 && arr[j] > key){
                arr[j+1] = arr[j];
                j--;
            }
            arr[j+1] = key;
        }
        return arr;
    }
    public static int[] quickSort(int[] arr , int low , int high){
        if (low<high){
            int pi = partition(arr, low, high);
            quickSort(arr,low,pi-1);
            quickSort(arr,pi+1,high);
        }
        return arr;
    }
    public static int partition(int[] arr , int low , int high){
        int pivot = arr[high];
        int i=low-1;
        for (int j=low ; j<high ; j++){
            if (arr[j]<pivot){
                i++;
                swap(arr,i,j);
            }
        }
        swap(arr,i+1,high);
        return i+1;
    }
    public static void swap(int[] arr,int a,int b){
        int temp = arr[a];
        arr[a] = arr[b];
        arr[b] = temp;
    }
    public static int[] mergesort(int[] arr , int left , int right){
        if (left<right){
            int mid = (left+right) / 2;
            mergesort(arr,left,mid);
            mergesort(arr,mid+1,right);

            merge(arr,left,mid,right);
        }
        return arr;
    }
    public static void merge(int[] arr , int left , int mid , int right){
        int n1 = mid-left+1;
        int n2 = right-mid;

        int[] l = new int[n1];
        int[] r = new int[n2];

        for (int i=0 ; i<n1 ; i++){
            l[i] = arr[left+i];
        }
        for (int j=0 ; j<n2 ; j++){
            r[j] = arr[mid+1+j];
        }
        int i=0 , j=0 , k=left;
        while (i<n1 && j<n2){
            if (l[i] <= r[j]){
                arr[k] = l[i];
                i++;
            }else{
                arr[k] = r[j];
                j++;
            }
            k++;
        }
        while (i<n1){
            arr[k++] = l[i++];
        }
        while (j<n2){
            arr[k++] = r[j++];
        }
    }
    public static void main(String[] args) {
        int[] arr = {6,7,3,4,6,8,2};
        System.out.println(Arrays.toString(mergesort(arr,0,arr.length-1)));
    }
}
