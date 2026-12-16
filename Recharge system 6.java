
import java.util.Scanner;

public class MobileRechargeSystem {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int choice, count = 0;
        double amount, total = 0;
        char again;

        System.out.println("===== MOBILE RECHARGE SYSTEM =====");

        do {
            System.out.println("\n1. Rs.199 - 28 Days");
            System.out.println("2. Rs.299 - 28 Days");
            System.out.println("3. Rs.399 - 56 Days");
            System.out.println("4. Custom Recharge");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    amount = 199;
                    break;

                case 2:
                    amount = 299;
                    break;

                case 3:
                    amount = 399;
                    break;

                case 4:
                    System.out.print("Enter recharge amount: ");
                    amount = sc.nextDouble();
                    break;

                default:
                    System.out.println("Invalid Choice!");
                    continue;
            }

            if (amount > 0) {
                total = total + amount;
                count++;

                System.out.println("Recharge Successful!");
                System.out.println("Recharge Amount: Rs." + amount);
            } else {
                System.out.println("Invalid Recharge Amount!");
            }

            System.out.print("Do you want another recharge? (Y/N): ");
            again = sc.next().charAt(0);

        } while (again == 'Y' || again == 'y');

        System.out.println("\n===== RECHARGE SUMMARY =====");

        int i = 1;
        while (i <= count) {
            System.out.println("Recharge " + i + " Completed");
            i++;
        }

        System.out.println("Total Recharges: " + count);
        System.out.println("Total Amount: Rs." + total);

        System.out.println("Thank You!");

        sc.close();
    }
}
