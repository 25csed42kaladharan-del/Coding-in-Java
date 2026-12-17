
import java.util.Scanner;

public class CinemaSeatBooking {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int rows = 5;
        int seats = 6;
        int choice, booked = 0;

        int[][] cinema = new int[rows][seats];

        System.out.println("===== CINEMA SEAT BOOKING SYSTEM =====");

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < seats; j++) {
                cinema[i][j] = 0;
            }
        }

        do {
            System.out.println("\n--- SEAT LAYOUT ---");

            System.out.print("    ");
            for (int j = 1; j <= seats; j++) {
                System.out.print(j + " ");
            }

            System.out.println();

            for (int i = 0; i < rows; i++) {
                System.out.print("Row " + (i + 1) + " ");
                for (int j = 0; j < seats; j++) {
                    if (cinema[i][j] == 0) {
                        System.out.print("O ");
                    } else {
                        System.out.print("X ");
                    }
                }
                System.out.println();
            }

            System.out.println("\n1. Book Seat");
            System.out.println("2. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            if (choice == 1) {
                System.out.print("Enter row number (1-5): ");
                int row = sc.nextInt();

                System.out.print("Enter seat number (1-6): ");
                int seat = sc.nextInt();

                if (row >= 1 && row <= rows &&
                    seat >= 1 && seat <= seats) {

                    if (cinema[row - 1][seat - 1] == 0) {
                        cinema[row - 1][seat - 1] = 1;
                        booked++;

                        System.out.println("Seat Booked Successfully!");
                    } else {
                        System.out.println("Seat Already Booked!");
                    }

                } else {
                    System.out.println("Invalid Seat Selection!");
                }

            } else if (choice != 2) {
                System.out.println("Invalid Choice!");
            }

        } while (choice != 2);

        System.out.println("\nTotal Seats Booked: " + booked);
        System.out.println("Thank You!");

        sc.close();
    }
}
