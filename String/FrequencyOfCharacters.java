package String;


public class FrequencyOfCharacters {
    public static void freq(String str){
        String s = str.toLowerCase();
        int[] freq = new int[26];
        for (int i=0 ; i<str.length() ; i++){
            freq[s.charAt(i) - 'a']++;
        }
        for (int i=0 ; i<26 ; i++){
            if (freq[i] != 0){
                System.out.print((char)(i+'a') +""+freq[i]+" ");
            }
        }
    }

    public static void main(String[] args) {
        freq("Samyuktha");
    }
}
