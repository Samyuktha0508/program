package numbers;

import java.util.Scanner;

public class AreaOfCircle {
    public static double area(double r){
       // return (22/7) * Math.pow(r,2);
        // or
        return 3.14 * r * r;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double r = sc.nextDouble();
        System.out.println(area(r));

    }
}
