package arrays;

public class frequencyOfElement {
    public static void frequency(int[] arr){
        boolean[] visited = new boolean[arr.length];
        for (int i = 0 ; i< arr.length ; i++){
            if(visited[i]){
                continue;
            }
            int count = 1;
            for (int j = i+1 ; j<arr.length ; j++){
                if (arr[i] == arr[j]){
                    count++;
                    visited[j] = true;
                }
            }
            System.out.println(arr[i] + " " + count);
        }
    }

    public static void main(String[] args) {
        int[] arr = { 10,9,3,10,6,9,6};
        frequency(arr);
    }
}
