import java.util.Scanner;

public class StudentMarks {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n, sum = 0, max;
        int[] marks = new int[50];

        System.out.print("Enter number of students: ");
        n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.print("Enter marks of student " + (i + 1) + ": ");
            marks[i] = sc.nextInt();
            sum += marks[i];
        }

        max = marks[0];
        for (int i = 1; i < n; i++) {
            if (marks[i] > max)
                max = marks[i];
        }

        System.out.println("Average Marks = " + (sum / (double)n));
        System.out.println("Highest Marks = " + max);
        sc.close();
    }
}
