
import java.util.Scanner;

public class UsernamePasswordValidator {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String username, password;

        System.out.println("===== USER LOGIN VALIDATION =====");

        System.out.print("Enter Username: ");
        username = sc.nextLine();

        System.out.print("Enter Password: ");
        password = sc.nextLine();

        if (username.equals("admin") && password.equals("java123")) {

            System.out.println("\nLogin Successful!");
            System.out.println("Welcome, " + username);

        } else {

            System.out.println("\nInvalid Username or Password!");
            System.out.println("Login Failed!");
        }

        System.out.println("\n----- STRING VALIDATION -----");

        System.out.println("Username Length: " + username.length());
        System.out.println("Password Length: " + password.length());

        if (username.isEmpty() || password.isEmpty()) {
            System.out.println("Username and Password cannot be empty.");
        } else {
            System.out.println("Input Validation Completed.");
        }

        sc.close();
    }
}
