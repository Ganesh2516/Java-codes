public class Mainn {
    public static void main(String[] args) {
        int num1 = 10;
        int num2 = 20;

        System.out.println("Before swapping: num1 = " + num1 + " num2 = " + num2);
        // Swap num1 and num2 without using a third variable
        num1 = num1 ^ num2;
        num2 = num1 ^ num2;
        num1 = num1 ^ num2;

        System.out.println("After swapping: num1 = " + num1 + " num2 = " + num2);
    }
}
