package numbers;

public class RootsOfQuadraticEquation {
    public static void roots(int a , int b , int c){
        int d = b*b - 4*a*c;

        if (d>0){
            double real1 = (-b + Math.sqrt(d))/(2*a);
            double real2 = (-b - Math.sqrt(d))/(2*a);
            System.out.println("Real And different "+real1+" "+real2);
        }
        else if(d==0){
            double real = (-b) / (2*a);
            System.out.println("Real and equal "+real);
        }else{
            double real = (-b)/(2*a);
            double img = Math.sqrt(d) / 2*a;
            System.out.println("Complex and Different"+real+" "+img);
        }
    }

    public static void main(String[] args) {
        roots(1,-3,-10);
        roots(1,-2,1);
        roots(1,1,1);
    }
}
