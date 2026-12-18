
import java.util.Scanner;

public class StudentMarksManagement {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n, total = 0;
        double average;

        System.out.println("===== STUDENT MARKS MANAGEMENT =====");

        System.out.print("Enter number of subjects: ");
        n = sc.nextInt();

        int[] marks = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter mark for Subject " + (i + 1) + ": ");
            marks[i] = sc.nextInt();

            total = total + marks[i];
        }

        average = (double) total / n;

        System.out.println("\n===== STUDENT RESULT =====");

        for (int i = 0; i < n; i++) {
            System.out.println("Subject " + (i + 1) + ": " + marks[i]);
        }

        System.out.println("--------------------------");
        System.out.println("Total Marks : " + total);
        System.out.println("Average     : " + average);

        if (average >= 90) {
            System.out.println("Grade       : A");
        }
        else if (average >= 75) {
            System.out.println("Grade       : B");
        }
        else if (average >= 50) {
            System.out.println("Grade       : C");
        }
        else {
            System.out.println("Grade       : Fail");
        }

        sc.close();
    }
}
