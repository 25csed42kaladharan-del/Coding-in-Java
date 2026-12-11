
import java.util.Scanner;

public class ElectricityBillCalculator {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int units;
        double bill;

        System.out.println("ELECTRICITY BILL CALCULATOR");

        System.out.print("Enter Consumer Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Consumer Number: ");
        int number = sc.nextInt();

        System.out.print("Enter Units Consumed: ");
        units = sc.nextInt();

        if (units <= 100) {
            bill = units * 1.5;
        }
        else if (units <= 200) {
            bill = (100 * 1.5) + (units - 100) * 2.5;
        }
        else if (units <= 300) {
            bill = (100 * 1.5) + (100 * 2.5)
                    + (units - 200) * 4;
        }
        else {
            bill = (100 * 1.5) + (100 * 2.5)
                    + (100 * 4) + (units - 300) * 5;
        }

        System.out.println("\n----- ELECTRICITY BILL -----");
        System.out.println("Consumer Name   : " + name);
        System.out.println("Consumer Number : " + number);
        System.out.println("Units Consumed  : " + units);
        System.out.println("Total Bill      : Rs." + bill);

        sc.close();
    }
}
