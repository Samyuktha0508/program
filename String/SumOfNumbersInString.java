package String;

public class SumOfNumbersInString {
    public static int sum(String s){
        int sum = 0;
        int num = 0;

        for (int i=0 ; i<s.length() ; i++){
            char ch = s.charAt(i);
            if (Character.isDigit(ch)){
                num = num*10 + (ch - '0');
            }else{
                sum += num;
                num = 0;
            }
        }
        sum+=num;
        return sum;
    }

    public static void main(String[] args) {
        System.out.println(sum("1xy23ab7"));
    }
}
