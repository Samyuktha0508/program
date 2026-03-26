package numbers;

public class replace0with1 {
    public static int replace(int num){
        int rev = 0;
        while (num>0){
            int digit = num%10;
            if (digit==0){
                rev = rev*10 + 1;
            }else{
                rev = rev*10 + digit;
            }
            num/=10;
        }
        while (rev>0){
            num = num*10 + rev%10;
            rev/=10;
        }
        return num;
    }

    public static void main(String[] args) {
        System.out.println(replace(206007));
    }
}
