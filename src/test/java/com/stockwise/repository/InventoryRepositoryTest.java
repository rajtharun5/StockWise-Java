
package com.stockwise.repository;

import com.stockwise.model.Product;
import com.stockwise.model.StockMovement;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Optional;
import java.util.TreeSet;

public class InventoryRepositoryTest {

    public static void main(String[] args) {

        InventoryRepository repository = new InventoryRepository();

        System.out.println("================================");
        System.out.println(" INVENTORY REPOSITORY TESTING");
        System.out.println("================================");

        // 1. Create Products

        Product laptop = new Product(
                101, "Laptop", "Electronics", 55000, 20, 5
        );

        Product mouse = new Product(
                102, "Mouse", "Electronics", 500, 50, 10
        );

        Product keyboard = new Product(
                103, "Keyboard", "Electronics", 1000, 30, 5
        );

        // 2. Add Products

        System.out.println("\n--- Adding Products ---");

        repository.addProduct(laptop);
        repository.addProduct(mouse);
        repository.addProduct(keyboard);

        check(
                repository.getProductCount() == 3,
                "Adding products"
        );

        // 3. Duplicate Product Test

        System.out.println("\n--- Duplicate Product Test ---");

        Product duplicate = new Product(
                101, "Gaming Laptop", "Electronics", 75000, 10, 3
        );

        repository.addProduct(duplicate);

        check(
                repository.getProductCount() == 3,
                "Duplicate product prevention"
        );

        // 4. Find Product Using Optional

        System.out.println("\n--- Find Product ---");

        Optional<Product> foundProduct =
                repository.findProductById(101);

        check(
                foundProduct.isPresent(),
                "Find existing product"
        );

        System.out.println(foundProduct.get());

        // 5. Search Products By Name

        System.out.println("\n--- Search Products ---");

        ArrayList<Product> results =
                repository.searchProductsByName("top");

        check(
                results.size() == 1,
                "Search products by name"
        );

        for (Product product : results) {
            System.out.println(product);
        }

        // 6. Update Product

        System.out.println("\n--- Update Product ---");

        Product updatedLaptop = new Product(
                101, "Laptop Pro", "Electronics", 60000, 25, 5
        );

        boolean updated =
                repository.updateProduct(updatedLaptop);

        check(updated, "Update product");

        System.out.println(
                repository.findProductById(101).get()
        );

        // 7. Display Products From HashMap

        System.out.println("\n--- Products From HashMap ---");

        repository.displayProductsFromMap();

        // 8. Sort Products By ID

        System.out.println("\n--- Sort Products By ID ---");

        ArrayList<Product> products =
                repository.getAllProducts();

        Collections.sort(products);

        for (Product product : products) {
            System.out.println(product);
        }

        // 9. Sort Products By Name

        System.out.println("\n--- Sort Products By Name ---");

        repository.sortProductsByName();

        for (Product product : repository.getAllProducts()) {
            System.out.println(product.getProductName());
        }

        // 10. Sort Products By Price

        System.out.println("\n--- Sort Products By Price ---");

        repository.sortProductsByPrice();

        for (Product product : repository.getAllProducts()) {
            System.out.println(
                    product.getProductName() + " - " +
                            product.getPrice()
            );
        }

        // 11. Sort Products By Price Descending

        System.out.println("\n--- Sort Products By Price Descending ---");

        repository.sortProductsByPriceDescending();

        for (Product product : repository.getAllProducts()) {
            System.out.println(
                    product.getProductName() + " - " +
                            product.getPrice()
            );
        }

        // 12. Sort Products By Quantity

        System.out.println("\n--- Sort Products By Quantity ---");

        repository.sortProductsByQuantity();

        for (Product product : repository.getAllProducts()) {
            System.out.println(
                    product.getProductName() + " - " +
                            product.getQuantity()
            );
        }

        // 13. Sort By Price And Quantity

        System.out.println("\n--- Sort By Price And Quantity ---");

        repository.sortProductsByPriceAndQuantity();

        for (Product product : repository.getAllProducts()) {
            System.out.println(
                    product.getProductName() + " - " +
                            product.getPrice() + " - " +
                            product.getQuantity()
            );
        }

        // 14. Product Categories

        System.out.println("\n--- Unique Categories ---");

        HashSet<String> categories =
                repository.getAllCategories();

        for (String category : categories) {
            System.out.println(category);
        }

        System.out.println(
                "Total Categories: " + categories.size()
        );

        // 15. Sorted Categories

        System.out.println("\n--- Sorted Categories ---");

        TreeSet<String> sortedCategories =
                repository.getSortedCategories();

        for (String category : sortedCategories) {
            System.out.println(category);
        }

        // 16. Stock Movement History

        System.out.println("\n--- Stock Movement History ---");

        StockMovement movement1 = new StockMovement(
                1, 101, "STOCK_IN", 10,
                LocalDateTime.now()
        );

        StockMovement movement2 = new StockMovement(
                2, 102, "STOCK_OUT", 5,
                LocalDateTime.now()
        );

        repository.addStockMovement(movement1);
        repository.addStockMovement(movement2);

        for (StockMovement movement :
                repository.getAllStockMovements()) {

            System.out.println(movement);
        }

        check(
                repository.getAllStockMovements().size() == 2,
                "Stock movement history"
        );

        // 17. Latest Stock Movement

        System.out.println("\n--- Latest Stock Movement ---");

        StockMovement latest =
                repository.getLatestStockMovement();

        check(
                latest != null && latest.getMovementId() == 2,
                "Latest stock movement"
        );

        System.out.println(latest);

        // 18. Remove Product By ID

        System.out.println("\n--- Remove Product By ID ---");

        Product removed =
                repository.removeProductById(102);

        check(
                removed != null,
                "Remove product by ID"
        );

        System.out.println("Removed Product: " + removed);

        // 19. Product Existence Check

        System.out.println("\n--- Product Existence Check ---");

        check(
                repository.productExists(101),
                "Existing product check"
        );

        check(
                !repository.productExists(102),
                "Deleted product check"
        );

        System.out.println(
                "Product 101 exists: " + repository.productExists(101)
        );

        System.out.println(
                "Product 102 exists: " + repository.productExists(102)
        );

        // 20. Delete Product

        System.out.println("\n--- Delete Product ---");

        boolean deleted = repository.deleteProduct(103);

        check(deleted, "Delete product");

        // 21. Final Product Count

        System.out.println("\n--- Final Product Count ---");

        check(
                repository.getProductCount() == 1,
                "Final product count"
        );

        System.out.println(
                "Total Products: " + repository.getProductCount()
        );

        System.out.println("\n================================");
        System.out.println(" ALL REPOSITORY TESTS PASSED");
        System.out.println("================================");
    }

    private static void check(boolean condition, String testName) {

        if (!condition) {
            throw new AssertionError(
                    "TEST FAILED: " + testName
            );
        }

        System.out.println("PASSED: " + testName);
    }
}
