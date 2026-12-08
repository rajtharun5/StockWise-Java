
package com.stockwise.model;

import java.util.Objects;

public class Product implements Comparable<Product> {

    private int productId;
    private String productName;
    private String category;
    private double price;
    private int quantity;
    private int minimumStock;

    // Constructor
    public Product(int productId, String productName, String category,
                   double price, int quantity, int minimumStock) {

        this.productId = productId;
        this.productName = productName;
        this.category = category;
        this.price = price;
        this.quantity = quantity;
        this.minimumStock = minimumStock;
    }

    // Getters and Setters
    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public int getMinimumStock() {
        return minimumStock;
    }

    public void setMinimumStock(int minimumStock) {
        this.minimumStock = minimumStock;
    }

    // Display Product Details
    @Override
    public String toString() {
        return "Product{" +
                "productId=" + productId +
                ", productName='" + productName + '\'' +
                ", category='" + category + '\'' +
                ", price=" + price +
                ", quantity=" + quantity +
                ", minimumStock=" + minimumStock +
                '}';
    }

    // Comparable: Sort Products By ID
    @Override
    public int compareTo(Product other) {
        Objects.requireNonNull(other, "Product cannot be null");
        return Integer.compare(this.productId, other.productId);
    }

    // Equals: Compare Products By ID
    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        Product other = (Product) obj;

        return this.productId == other.productId;
    }

    // HashCode: Generate Hash Based On ID
    @Override
    public int hashCode() {
        return Integer.hashCode(productId);
    }
}
