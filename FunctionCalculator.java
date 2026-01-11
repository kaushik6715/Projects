import java.util.Scanner;

public class FunctionCalculator {

    static int add(int a, int b) { return a + b; }
    static int subtract(int a, int b) { return a - b; }
    static int multiply(int a, int b) { return a * b; }
    static double divide(int a, int b) { return (double) a / b; }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int n1 = sc.nextInt();

        System.out.print("Enter second number: ");
        int n2 = sc.nextInt();

        System.out.println("\n--- Calculator ---");
        System.out.println("Addition: " + add(n1, n2));
        System.out.println("Subtraction: " + subtract(n1, n2));
        System.out.println("Multiplication: " + multiply(n1, n2));
        System.out.println("Division: " + divide(n1, n2));
    }
}
