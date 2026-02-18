import java.util.Scanner;

public class Add_Product {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean isValid;

        do {
            System.out.println("Enter Product ID: ");
            String product_Id = scanner.nextLine();

            System.out.println("Enter Product Name: ");
            String product_Name = scanner.nextLine();

            System.out.println("Enter Product Category: ");
            String product_Category = scanner.nextLine();

            System.out.println("Enter Product Price: ");
            double product_Price = scanner.nextDouble();

            System.out.println("Enter Product Stock: ");
            int product_Stock = scanner.nextInt();
            scanner.nextLine();

            isValid = checkProductDetails(product_Id, product_Name, product_Category, product_Price, product_Stock);

            if (!isValid) {
                System.out.println("Product details are not correct. Please re-enter the details.");
            }

        } while (!isValid);

        System.out.println("Product details are added successfully.");
        scanner.close();
    }

    private static boolean checkProductDetails(String productId, String productName, String productCategory, double productPrice, int productStock) {

        if (productId.isEmpty() || productName.isEmpty() || productCategory.isEmpty() || productPrice <= 0 || productStock < 0) {
            return false;
        }
        return true;
    }
}

