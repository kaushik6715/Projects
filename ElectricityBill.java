import java.util.Scanner;

public class ElectricityBill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n, units;
        double bill;

        System.out.print("Enter number of consumers: ");
        n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            System.out.print("\nConsumer " + i + " - Enter units consumed: ");
            units = sc.nextInt();

            if (units <= 100)
                bill = units * 1.5;
            else if (units <= 300)
                bill = 100 * 1.5 + (units - 100) * 2.5;
            else
                bill = 100 * 1.5 + 200 * 2.5 + (units - 300) * 4.0;

            System.out.println("Electricity Bill = ₹" + bill);
        }
        sc.close();
    }
}
