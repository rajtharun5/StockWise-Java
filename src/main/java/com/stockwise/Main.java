
package com.stockwise;

import com.stockwise.model.Product;
import com.stockwise.model.StockMovement;
import com.stockwise.repository.InventoryRepository;
import com.stockwise.service.ProductService;
import com.stockwise.service.StockService;
import com.stockwise.service.ReportService;
import com.stockwise.util.InputValidator;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);

    private static ProductService productService;
    private static StockService stockService;
    private static ReportService reportService;

    public static void main(String[] args) {

        InventoryRepository repository = new InventoryRepository();

        productService = new ProductService(repository);
        stockService = new StockService(repository);
        reportService = new ReportService(repository);

        System.out.println("==================================");
        System.out.println("   STOCKWISE INVENTORY SYSTEM");
        System.out.println("==================================");

        int choice;

        do {
            displayMenu();

            choice = readInt("Enter your choice: ");

            switch (choice) {

                case 1:
                    addProduct();
                    break;

                case 2:
                    viewAllProducts();
                    break;

                case 3:
                    searchProduct();
                    break;

                case 4:
                    updateProduct();
                    break;

                case 5:
                    deleteProduct();
                    break;

                case 6:
                    stockIn();
                    break;

                case 7:
                    stockOut();
                    break;

                case 8:
                    viewStockMovementHistory();
                    break;

                case 9:
                    viewLowStockProducts();
                    break;

                case 10:
                    displayInventoryReports();
                    break;

                case 0:
                    System.out.println("Thank you for using StockWise!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 0);

        scanner.close();
    }

    // Display Main Menu
    private static void displayMenu() {

        System.out.println("\n========== MAIN MENU ==========");
        System.out.println("1. Add Product");
        System.out.println("2. View All Products");
        System.out.println("3. Search Product");
        System.out.println("4. Update Product");
        System.out.println("5. Delete Product");
        System.out.println("6. Stock In");
        System.out.println("7. Stock Out");
        System.out.println("8. View Stock Movement History");
        System.out.println("9. View Low Stock Products");
        System.out.println("10. Inventory Reports");
        System.out.println("0. Exit");
        System.out.println("===============================");
    }

    // Add Product
    private static void addProduct() {

        System.out.println("\n--- Add Product ---");

        int id = readInt("Enter product ID: ");

        System.out.print("Enter product name: ");
        String name = scanner.nextLine();

        System.out.print("Enter category: ");
        String category = scanner.nextLine();

        double price = readDouble("Enter price: ");

        int quantity = readInt("Enter quantity: ");

        int minimumStock =
                readInt("Enter minimum stock level: ");

        if (!InputValidator.isValidProductId(id) ||
                !InputValidator.isValidProductName(name) ||
                !InputValidator.isValidCategory(category) ||
                !InputValidator.isValidPrice(price) ||
                !InputValidator.isValidQuantity(quantity) ||
                !InputValidator.isValidMinimumStock(minimumStock)) {

            System.out.println("Invalid product details!");
            return;
        }

        Product product = new Product(
                id,
                name.trim(),
                category.trim(),
                price,
                quantity,
                minimumStock
        );

        productService.addProduct(product);
    }

    // View All Products
    private static void viewAllProducts() {

        System.out.println("\n--- All Products ---");

        ArrayList<Product> products =
                productService.getAllProducts();

        displayProducts(products);
    }

    // Search Product
    private static void searchProduct() {

        System.out.println("\n--- Search Product ---");

        int id = readInt("Enter product ID: ");

        productService.findProductById(id)
                .ifPresentOrElse(
                        System.out::println,
                        () -> System.out.println("Product not found!")
                );
    }

    // Update Product
    private static void updateProduct() {

        System.out.println("\n--- Update Product ---");

        int id = readInt("Enter product ID to update: ");

        if (productService.findProductById(id).isEmpty()) {
            System.out.println("Product not found!");
            return;
        }

        System.out.print("Enter new product name: ");
        String name = scanner.nextLine();

        System.out.print("Enter new category: ");
        String category = scanner.nextLine();

        double price = readDouble("Enter new price: ");

        int quantity = readInt("Enter new quantity: ");

        int minimumStock =
                readInt("Enter new minimum stock: ");

        if (!InputValidator.isValidProductName(name) ||
                !InputValidator.isValidCategory(category) ||
                !InputValidator.isValidPrice(price) ||
                !InputValidator.isValidQuantity(quantity) ||
                !InputValidator.isValidMinimumStock(minimumStock)) {

            System.out.println("Invalid product details!");
            return;
        }

        Product updatedProduct = new Product(
                id,
                name.trim(),
                category.trim(),
                price,
                quantity,
                minimumStock
        );

        productService.updateProduct(updatedProduct);
    }

    // Delete Product
    private static void deleteProduct() {

        System.out.println("\n--- Delete Product ---");

        int id = readInt("Enter product ID: ");

        productService.deleteProduct(id);
    }

    // Stock In
    private static void stockIn() {

        System.out.println("\n--- Stock In ---");

        int id = readInt("Enter product ID: ");

        int quantity =
                readInt("Enter quantity to add: ");

        stockService.stockIn(id, quantity);
    }

    // Stock Out
    private static void stockOut() {

        System.out.println("\n--- Stock Out ---");

        int id = readInt("Enter product ID: ");

        int quantity =
                readInt("Enter quantity to remove: ");

        stockService.stockOut(id, quantity);
    }

    // View Stock Movement History
    private static void viewStockMovementHistory() {

        System.out.println("\n--- Stock Movement History ---");

        ArrayList<StockMovement> movements =
                new ArrayList<>(
                        stockService.getAllStockMovements()
                );

        if (movements.isEmpty()) {
            System.out.println("No stock movements found!");
            return;
        }

        for (StockMovement movement : movements) {
            System.out.println(movement);
        }
    }

    // View Low Stock Products
    private static void viewLowStockProducts() {

        System.out.println("\n--- Low Stock Products ---");

        ArrayList<Product> products =
                reportService.getLowStockProducts();

        displayProducts(products);
    }

    // Inventory Reports
    private static void displayInventoryReports() {

        System.out.println("\n--- Inventory Reports ---");

        System.out.println(
                "Total Products: " +
                        reportService.getTotalProducts()
        );

        System.out.println(
                "Total Inventory Quantity: " +
                        reportService.getTotalQuantity()
        );

        System.out.println(
                "Total Inventory Value: Rs. " +
                        reportService.getTotalInventoryValue()
        );

        System.out.println("\n--- Products By Category ---");

        HashMap<String, ArrayList<Product>> categoryMap =
                reportService.getProductsByCategory();

        if (categoryMap.isEmpty()) {
            System.out.println("No products available!");
        }

        for (String category : categoryMap.keySet()) {

            System.out.println("\nCategory: " + category);

            for (Product product : categoryMap.get(category)) {
                System.out.println(product);
            }
        }

        System.out.println("\n--- Sorted Categories ---");

        System.out.println(
                reportService.getSortedCategories()
        );
    }

    // Display Products
    private static void displayProducts(
            ArrayList<Product> products) {

        if (products.isEmpty()) {
            System.out.println("No products found!");
            return;
        }

        for (Product product : products) {
            System.out.println(product);
        }
    }

    // Read Integer Safely
    private static int readInt(String message) {

        while (true) {

            System.out.print(message);

            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid integer!");
            }
        }
    }

    // Read Double Safely
    private static double readDouble(String message) {

        while (true) {

            System.out.print(message);

            try {
                return Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
            }
        }
    }
}
