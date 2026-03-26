package String;

public class CountNumberOfVowelsConsonantsAndSpaces {
    public static void count(String s){
        int vowels = 0;
        int consonants = 0;
        int space = 0;
        String str = s.toLowerCase();
        for (int i=0 ; i<s.length();i++){
            char ch = s.charAt(i);
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u'){
                vowels++;
            }else if(ch >= 'a' && ch<='z'){
                consonants++;
            }else if(ch==' '){
                space++;
            }
        }
        System.out.println("vowels:"+vowels);
        System.out.println("Consonants:"+consonants);
        System.out.println("Spaces:"+space);
    }

    public static void main(String[] args) {
        count("sam yuk tha.");
    }
}
