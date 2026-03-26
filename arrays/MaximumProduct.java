package arrays;

public class MaximumProduct {
    public static int maxProduct(int[] arr){
        int max = Integer.MIN_VALUE;
        for(int i=0 ; i<arr.length ; i++){
            int product = 1;
            for (int j=i ; j<arr.length ; j++){
                product *= arr[j];
                if (product > max){
                    max = product;
                }
            }
        }
        return max;
    }

    public static void main(String[] args) {
        int[] arr1 = {1,2,3,4,5,0};
        int[] arr2 = {1,2,-3,0,-4,-5};
        System.out.println(maxProduct(arr1));
        System.out.println(maxProduct(arr2));
    }
}
