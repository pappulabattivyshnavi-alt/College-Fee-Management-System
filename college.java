
import java.util.Scanner;

public class CollegeFeeManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String studentName;
        int rollNumber;
        double totalFee;
        double paidFee;

        System.out.println("===== COLLEGE FEE MANAGEMENT SYSTEM =====");

        System.out.print("Enter Student Name: ");
        studentName = sc.nextLine();

        System.out.print("Enter Roll Number: ");
        rollNumber = sc.nextInt();

        System.out.print("Enter Total College Fee: ");
        totalFee = sc.nextDouble();

        System.out.print("Enter Paid Fee: ");
        paidFee = sc.nextDouble();

        if (totalFee < 0 || paidFee < 0 || paidFee > totalFee) {
            System.out.println("Invalid Fee Details!");
        } else {

            double balance = totalFee - paidFee;

            System.out.println("\n===== FEE DETAILS =====");
            System.out.println("Student Name: " + studentName);
            System.out.println("Roll Number: " + rollNumber);
            System.out.println("Total Fee: Rs. " + totalFee);
            System.out.println("Paid Fee: Rs. " + paidFee);
            System.out.println("Pending Fee: Rs. " + balance);

            if (balance == 0) {
                System.out.println("Fee Status: FULLY PAID");
            } else {
                System.out.println("Fee Status: PAYMENT PENDING");
            }
        }

        sc.close();
    }
}
