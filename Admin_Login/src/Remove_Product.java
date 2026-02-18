import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Remove_Product {
    static class Product {
        String productID;
        String productName;
        String productCategory;
        double productPrice;
        int productStock;

        Product(String productID, String productName, String productCategory, double productPrice, int productStock) {
            this.productID = productID;
            this.productName = productName;
            this.productCategory = productCategory;
            this.productPrice = productPrice;
            this.productStock = productStock;
        }

    }

    public static void main(String[] args) {
        Scanner obj4 = new Scanner(System.in);
        Map<String, Product> productCategory = new HashMap<>();

        productCategory.put("1001", new Product("1001", "TV", "LG", 195000, 30));
        productCategory.put("1002", new Product("1002", "Camera", "Canon", 150000, 20));

        System.out.print("Enter product ID to delete: ");
        String productID = obj4.nextLine();

        if (productCategory.containsKey(productID)) {
            productCategory.remove(productID);
            System.out.println("Product with ID " + productID + " has been deleted successfully.");
        } else {
            System.out.println("Product ID is incorrect. No product found.");
        }

        obj4.close();
    }
}

