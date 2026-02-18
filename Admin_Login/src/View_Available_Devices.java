import java.util.Scanner;

public class View_Available_Devices {
    public static void main(String[] args) {
        Scanner obj6 = new Scanner(System.in);

        System.out.println("Welcome to the Device Viewer!");

        String[] categories = {"Laptop", "Camera", "Iphone", "Android Phone"};
        System.out.println("Available device categories:");
        for (int i = 0; i < categories.length; i++) {
            System.out.println((i + 1) + ". " + categories[i]);
        }

        System.out.print("Select the number of the category you need: ");
        int categoryChoice = obj6.nextInt();

        System.out.print("Enter the quantity you want to buy: ");
        int quantity = obj6.nextInt();

        if (categoryChoice >= 1 && categoryChoice <= categories.length && quantity > 0) {
            System.out.println("You have added " + quantity + " " + categories[categoryChoice - 1] + "Add to your cart.");
        } else {
            System.out.println("Invalid selection or quantity.");
        }

        obj6.close();
    }
}
