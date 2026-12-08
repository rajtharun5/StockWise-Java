
package com.stockwise.service;

import com.stockwise.model.Product;
import com.stockwise.repository.InventoryRepository;

import java.util.ArrayList;
import java.util.Objects;
import java.util.Optional;

public class ProductService {

    private final InventoryRepository inventoryRepository;

    public ProductService(InventoryRepository inventoryRepository) {
        this.inventoryRepository = Objects.requireNonNull(
                inventoryRepository,
                "InventoryRepository cannot be null!"
        );
    }

    // Validate Product
    private boolean isValidProduct(Product product) {

        if (product == null) {
            System.out.println("Invalid product!");
            return false;
        }

        if (product.getProductId() <= 0) {
            System.out.println("Product ID must be positive!");
            return false;
        }

        if (product.getProductName() == null ||
                product.getProductName().trim().isEmpty()) {
            System.out.println("Product name cannot be empty!");
            return false;
        }

        if (product.getCategory() == null ||
                product.getCategory().trim().isEmpty()) {
            System.out.println("Product category cannot be empty!");
            return false;
        }

        if (!Double.isFinite(product.getPrice()) ||
                product.getPrice() < 0 ||
                product.getQuantity() < 0 ||
                product.getMinimumStock() < 0) {
            System.out.println("Invalid price, quantity or minimum stock!");
            return false;
        }

        return true;
    }

    // Add Product
    public boolean addProduct(Product product) {

        if (!isValidProduct(product)) {
            return false;
        }

        if (inventoryRepository.productExists(product.getProductId())) {
            System.out.println("Product ID already exists!");
            return false;
        }

        inventoryRepository.addProduct(product);
        return true;
    }

    // Get All Products
    public ArrayList<Product> getAllProducts() {
        return inventoryRepository.getAllProducts();
    }

    // Find Product By ID
    public Optional<Product> findProductById(int productId) {

        if (productId <= 0) {
            return Optional.empty();
        }

        return inventoryRepository.findProductById(productId);
    }

    // Search Products By Name
    public ArrayList<Product> searchProductsByName(String keyword) {

        if (keyword == null || keyword.trim().isEmpty()) {
            return new ArrayList<>();
        }

        return inventoryRepository.searchProductsByName(keyword.trim());
    }

    // Update Product
    public boolean updateProduct(Product updatedProduct) {

        if (!isValidProduct(updatedProduct)) {
            return false;
        }

        return inventoryRepository.updateProduct(updatedProduct);
    }

    // Delete Product
    public boolean deleteProduct(int productId) {

        if (productId <= 0) {
            return false;
        }

        return inventoryRepository.deleteProduct(productId);
    }

    // Sort Products By Name
    public ArrayList<Product> sortProductsByName() {

        inventoryRepository.sortProductsByName();

        return inventoryRepository.getAllProducts();
    }

    // Sort Products By Price Ascending
    public ArrayList<Product> sortProductsByPrice() {

        inventoryRepository.sortProductsByPrice();

        return inventoryRepository.getAllProducts();
    }

    // Sort Products By Price Descending
    public ArrayList<Product> sortProductsByPriceDescending() {

        inventoryRepository.sortProductsByPriceDescending();

        return inventoryRepository.getAllProducts();
    }

    // Get Product Count
    public int getProductCount() {
        return inventoryRepository.getProductCount();
    }
}
