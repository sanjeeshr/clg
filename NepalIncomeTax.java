import java.util.Scanner;

/**
 * Write a description of class NepalIncomeTax here.
 *
 * @author Sanjeewani Shrestha
 * @version v1.0
 */
public class NepalIncomeTax 
{ 
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter your annual income (NPR): ");
        double income = input.nextDouble();

        double tax = 0;

        if (income <= 500000) {
            tax = income * 0.01;
        }
        else if (income <= 700000) {
            tax = (500000 * 0.01)
                + (income - 500000) * 0.10;
        }
        else if (income <= 1200000) {
            tax = (500000 * 0.01)
                + (200000 * 0.10)
                + (income - 700000) * 0.20;
        }
        else if (income <= 2000000) {
            tax = (500000 * 0.01)
                + (200000 * 0.10)
                + (500000 * 0.20)
                + (income - 1200000) * 0.30;
        }
        else if (income <= 5000000) {
            tax = (500000 * 0.01)
                + (200000 * 0.10)
                + (500000 * 0.20)
                + (800000 * 0.30)
                + (income - 2000000) * 0.36;
        }
        else {
            tax = (500000 * 0.01)
                + (200000 * 0.10)
                + (500000 * 0.20)
                + (800000 * 0.30)
                + (3000000 * 0.36)
                + (income - 5000000) * 0.39;
        }

        System.out.println("Total Tax Payable: NPR " + tax);
    } 
}
