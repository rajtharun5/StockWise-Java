
package com.stockwise.util;

public class InputValidator {

    // Validate Product ID
    public static boolean isValidProductId(int productId) {
        return productId > 0;
    }

    // Validate Product Name
    public static boolean isValidProductName(String productName) {
        return productName != null &&
                !productName.trim().isEmpty();
    }

    // Validate Product Category
    public static boolean isValidCategory(String category) {
        return category != null &&
                !category.trim().isEmpty();
    }

    // Validate Price
    public static boolean isValidPrice(double price) {
        return Double.isFinite(price) && price >= 0;
    }

    // Validate Quantity
    public static boolean isValidQuantity(int quantity) {
        return quantity >= 0;
    }

    // Validate Stock Operation Quantity
    public static boolean isValidStockQuantity(int quantity) {
        return quantity > 0;
    }

    // Validate Minimum Stock
    public static boolean isValidMinimumStock(int minimumStock) {
        return minimumStock >= 0;
    }
}
