
import java.util.Scanner;

public class OnlineShoppingBillGenerator {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n, quantity;
        String product;
        double price, total = 0;

        System.out.println("===== ONLINE SHOPPING BILL =====");

        System.out.print("Enter number of products: ");
        n = sc.nextInt();
        sc.nextLine();

        for (int i = 1; i <= n; i++) {

            System.out.println("\nProduct " + i);

            System.out.print("Enter product name: ");
            product = sc.nextLine();

            System.out.print("Enter product price: ");
            price = sc.nextDouble();

            System.out.print("Enter quantity: ");
            quantity = sc.nextInt();
            sc.nextLine();

            double amount = price * quantity;
            total = total + amount;

            System.out.println("Product Amount: Rs." + amount);
        }

        System.out.println("\n===== FINAL SHOPPING BILL =====");
        System.out.println("Total Amount: Rs." + total);

        sc.close();
    }
}
