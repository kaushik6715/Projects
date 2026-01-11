import java.util.Scanner;

public class Calculator {

    static int add(int a, int b) {
        return a + b;
    }

    static int sub(int a, int b) {
        return a - b;
    }

    static int mul(int a, int b) {
        return a * b;
    }

    static double div(int a, int b) {
        return (double)a / b;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a, b;

        System.out.print("Enter two numbers: ");
        a = sc.nextInt();
        b = sc.nextInt();

        System.out.println("Addition = " + add(a, b));
        System.out.println("Subtraction = " + sub(a, b));
        System.out.println("Multiplication = " + mul(a, b));
        System.out.println("Division = " + div(a, b));

        sc.close();
    }
}
