
import java.util.Scanner;

public class RestaurantBillingSystem {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int choice, quantity;
        double price = 0, total;

        System.out.println("===== RESTAURANT BILLING SYSTEM =====");
        System.out.println("1. Pizza       - Rs.150");
        System.out.println("2. Burger      - Rs.100");
        System.out.println("3. Sandwich    - Rs.80");
        System.out.println("4. Fried Rice  - Rs.120");
        System.out.println("5. Coffee      - Rs.50");

        System.out.print("Enter your choice: ");
        choice = sc.nextInt();

        System.out.print("Enter quantity: ");
        quantity = sc.nextInt();

        switch (choice) {
            case 1:
                price = 150;
                break;

            case 2:
                price = 100;
                break;

            case 3:
                price = 80;
                break;

            case 4:
                price = 120;
                break;

            case 5:
                price = 50;
                break;

            default:
                System.out.println("Invalid Food Choice!");
        }

        if (choice >= 1 && choice <= 5 && quantity > 0) {
            total = price * quantity;

            System.out.println("\n----- CUSTOMER BILL -----");
            System.out.println("Item Price : Rs." + price);
            System.out.println("Quantity   : " + quantity);
            System.out.println("Total Bill : Rs." + total);
        }
        else if (choice >= 1 && choice <= 5) {
            System.out.println("Invalid Quantity!");
        }

        System.out.println("\nThank You! Visit Again.");

        sc.close();
    }
}
