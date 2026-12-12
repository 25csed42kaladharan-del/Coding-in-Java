
import java.util.Scanner;

public class ATMTransactionSystem {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double balance = 10000;
        double amount;
        int choice;

        System.out.println("===== ATM TRANSACTION SYSTEM =====");

        System.out.println("1. Balance Enquiry");
        System.out.println("2. Cash Withdrawal");
        System.out.println("3. Cash Deposit");

        System.out.print("Enter your choice: ");
        choice = sc.nextInt();

        if (choice == 1) {
            System.out.println("Available Balance: Rs." + balance);
        }
        else if (choice == 2) {
            System.out.print("Enter withdrawal amount: ");
            amount = sc.nextDouble();

            if (amount > 0 && amount <= balance) {
                balance = balance - amount;
                System.out.println("Withdrawal Successful!");
                System.out.println("Remaining Balance: Rs." + balance);
            }
            else {
                System.out.println("Invalid Amount or Insufficient Balance");
            }
        }
        else if (choice == 3) {
            System.out.print("Enter deposit amount: ");
            amount = sc.nextDouble();

            if (amount > 0) {
                balance = balance + amount;
                System.out.println("Deposit Successful!");
                System.out.println("Updated Balance: Rs." + balance);
            }
            else {
                System.out.println("Invalid Deposit Amount");
            }
        }
        else {
            System.out.println("Invalid Choice!");
        }

        System.out.println("Thank You for Using ATM");

        sc.close();
    }
}
