package String;

public class LargestWord {
    public static String largestWord(String s){
        String maxWord = "";
        for (String word : s.split(" ")){
            if (word.length() > maxWord.length()){
                maxWord = word;
            }
        }
        return maxWord;
    }

    public static void main(String[] args) {
        System.out.println(largestWord("The largest word in the string"));
    }
}
