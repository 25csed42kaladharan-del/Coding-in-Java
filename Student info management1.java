
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int rollNo;
        String name;
        int age;
        String department;
        double cgpa;
        char grade;

        System.out.println("STUDENT INFORMATION MANAGEMENT");

        System.out.print("Enter Roll Number: ");
        rollNo = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Student Name: ");
        name = sc.nextLine();

        System.out.print("Enter Age: ");
        age = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Department: ");
        department = sc.nextLine();

        System.out.print("Enter CGPA: ");
        cgpa = sc.nextDouble();

        System.out.print("Enter Grade: ");
        grade = sc.next().charAt(0);

        System.out.println("\n----- STUDENT DETAILS -----");
        System.out.println("Roll Number : " + rollNo);
        System.out.println("Name        : " + name);
        System.out.println("Age         : " + age);
        System.out.println("Department  : " + department);
        System.out.println("CGPA        : " + cgpa);
        System.out.println("Grade       : " + grade);

        sc.close();
    }
}
