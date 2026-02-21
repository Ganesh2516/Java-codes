import java.util.Scanner;

public class FloattoFraction16 {
public int findGCDRecursive(int a, int b) {
        if (b == 0) 
            return a;
        else 
            return findGCDRecursive(b, a % b);
        
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a floating point number: ");
        double number = scanner.nextDouble();
        int denominator = 1000000;
        int numerator = (int) (number * denominator);
        FloattoFraction16 obj = new FloattoFraction16();
        int gcd = obj.findGCDRecursive(numerator, denominator);
        numerator /= gcd;
        denominator /= gcd;
        System.out.println("Fractional form: " + numerator + "/" + denominator);
    }
 
}