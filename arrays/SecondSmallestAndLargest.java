package arrays;

public class SecondSmallestAndLargest {
    public static int secondLargest(int[] arr){
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;
        for(int n:arr){
            if (n > largest){
                secondLargest = largest;
                largest = n;
            }else if(n > secondLargest && n!=largest){
                secondLargest = n;
            }
        }
        return secondLargest;
    }
    public static int secondSmallest(int[] arr){
        int smallest = Integer.MAX_VALUE;
        int secondSmallest = Integer.MAX_VALUE;
        for(int n : arr){
            if(n<smallest){
                secondSmallest = smallest;
                smallest=n;
            }else if(n < secondSmallest && n != smallest){
                secondSmallest = n;
            }
        }
        return secondSmallest;
    }
    public static void main(String[] args){
        int[] arr = {1,4,3,9,6,5};
        System.out.println(secondLargest(arr));
        System.out.println(secondSmallest(arr));
    }
}
