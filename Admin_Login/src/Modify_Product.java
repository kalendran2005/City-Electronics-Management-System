import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Modify_Product {
    static class Product {
        String productName;
        String productCategory;
        double productPrice;
        int productStock;

        Product(String productName, String productCategory, double productPrice, int productStock) {
            this.productName = productName;
            this.productCategory = productCategory;
            this.productPrice = productPrice;
            this.productStock = productStock;
        }

        @Override
        public String toString() {
            return "Product{" +
                    "productName='" + productName + '\'' +
                    ", productCategory='" + productCategory + '\'' +
                    ", productPrice=" + productPrice +
                    ", productStock=" + productStock +
                    '}';
        }
    }

    public static void main(String[] args) {
        Scanner obj3 = new Scanner(System.in);
        Map<String, Product> productCatalog = new HashMap<>();

        // Sample product for testing
        productCatalog.put("1001", new Product("TV", "Samsung", 250000, 25));

        boolean productFound = false;
        String productID = "";

        while (!productFound) {
            System.out.print("Enter product ID to modify: ");
            productID = obj3.nextLine();

            if (productCatalog.containsKey(productID)) {
                productFound = true;
            } else {
                System.out.println("Product ID is incorrect. Please try again.");
            }
        }

        Product product = productCatalog.get(productID);
        System.out.println("Current product details: " + product);

        System.out.print("Enter new product name: ");
        String productName = obj3.nextLine();
        System.out.print("Enter new product category: ");
        String productCategory = obj3.nextLine();
        System.out.print("Enter new product price: ");
        double productPrice = obj3.nextDouble();
        System.out.print("Enter new product stock: ");
        int productStock = obj3.nextInt();

        // Update product details
        product.productName = productName;
        product.productCategory = productCategory;
        product.productPrice = productPrice;
        product.productStock = productStock;

        System.out.println("Product details updated successfully.");
        System.out.println("Updated product details: " + product);

        obj3.close();
    }
}
