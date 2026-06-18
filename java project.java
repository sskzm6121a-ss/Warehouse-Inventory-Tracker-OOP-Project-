import java.util.*;

class Product {
    private String productName;
    private int quantity;
    private int threshold;

    public Product(String productName, int quantity, int threshold) {
        this.productName = productName;
        this.quantity = quantity;
        this.threshold = threshold;
    }

    public String getProductName() {
        return productName;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getThreshold() {
        return threshold;
    }

    public boolean isLowStock() {
        return quantity < threshold;
    }

    public String getStockStatus() {
        if (isLowStock()) {
            return "Low Stock Alert!";
        }
        return "Stock OK";
    }
}

class InventoryManager {
    private Product[] products;

    public InventoryManager(Product[] products) {
        this.products = products;
    }

    public void checkLowStock() {
        System.out.println("Checking Inventory...");

        for (Product p : products) {
            System.out.println("Product: " + p.getProductName()
                    + " - " + p.getStockStatus());
        }
    }
}

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        sc.nextLine();

        Product[] products = new Product[n];

        for (int i = 0; i < n; i++) {
            String name = sc.next();
            int quantity = sc.nextInt();
            int threshold = sc.nextInt();

            products[i] = new Product(name, quantity, threshold);
        }

        InventoryManager manager = new InventoryManager(products);
        manager.checkLowStock();
    }
}