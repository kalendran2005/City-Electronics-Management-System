import java.util.Scanner;

public class Display_Payment_Amount {
    public static void main(String[] args) {
        Scanner obj7 = new Scanner(System.in);

        System.out.println("Welcome to the Payment Calculator!");

        System.out.print("Enter the price of the selected device: ");
        double price = obj7.nextDouble();

        System.out.print("Enter the quantity of the selected devices: ");
        int quantity = obj7.nextInt();

        double totalAmount = price * quantity;

        System.out.print("Enter the discount percentage (if any, else enter 0): ");
        double discount = obj7.nextDouble();
        if (discount > 0) {
            totalAmount = totalAmount - (totalAmount * (discount / 100));
        }

        System.out.println("The total amount to be paid is: Rs " + totalAmount);

        System.out.println("Thank you for using the Payment Calculator!");

        obj7.close();
    }
}
