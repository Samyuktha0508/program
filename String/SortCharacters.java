package String;

public class SortCharacters {
    public static String sort(String str){
        char[] arr = str.toCharArray();
        for (int i=0 ; i<str.length()-1; i++){
            for (int j=0 ; j<str.length()-i-1 ; j++){
                if (arr[j] > arr[j+1]){
                    char temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
        String res = new String(arr);
        return res;
    }
    public static void main(String[] args) {
        System.out.println(sort("samyuktha"));
    }
}
