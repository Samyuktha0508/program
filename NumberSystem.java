import javax.xml.crypto.dsig.spec.XSLTTransformParameterSpec;
import java.util.Scanner;

public class NumberSystem {
    public static int binaryToDecimal(String n){
        int decimal = 0;
        int power = 0;
        for (int i=n.length()-1 ; i>=0 ; i++){
            int digit = n.charAt(i)-'0';
            decimal += digit*Math.pow(2,power);
            power++;
        }
        return power;
    }
    public static void binaryToOctal(String s){
        if(s.length() % 3 == 1){
            s = "00"+s;
        }else if (s.length() % 3 == 2){
            s = "0"+s;
        }
        int octal = 0;
        for (int i=0 ; i<s.length() ; i+=3){
             int value = (s.charAt(i)-'0') * 4 + (s.charAt(i+1)-'0') * 2 + (s.charAt(i+2)-'0') * 1;
             octal = octal*10 + value;
        }
        System.out.println(octal);
    }
    public static void decimalToBinary(int decimal){
        String binary = "";
        while (decimal>0){
            int rem = decimal%2;
            binary = rem + binary;
            decimal/=2;
        }
        System.out.println(binary);
    }
    public static void decimalToOctal(int decimal){
        String octal = "";
        while(decimal>0){
            int rem = decimal%8;
            octal = rem +  octal;
            decimal/=8;
        }
        System.out.println(octal);
    }
    public static int OctalToDecimal(int octal){
        int power = 0;
        int decimal = 0;
        while(octal>0){
            decimal += (octal%10) * Math.pow(8,power);
            power++;
            octal/=10;
        }
        return decimal;
    }
    public static void octalToBinary(int octal){
        int decimal = OctalToDecimal(octal);
        decimalToBinary(decimal);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
//        String binary = sc.next();
//        System.out.println(binaryToDecimal(binary));
//        String octal = sc.next();
//        binaryToOctal(octal);
//        int decimal = sc.nextInt();
//        decimalToBinary(decimal);
//        int decimal = sc.nextInt();
//        decimalToOctal(decimal);
        int octal = sc.nextInt();
        System.out.println(OctalToDecimal(octal));
        octalToBinary(octal);
    }
}
