
package com.stockwise.repository;

import com.stockwise.model.Product;
import com.stockwise.model.StockMovement;

import java.util.*;

public class InventoryRepository {

    private final ArrayList<Product> products = new ArrayList<>();
    private final HashMap<Integer, Product> productsById = new HashMap<>();
    private final LinkedList<StockMovement> stockMovements = new LinkedList<>();

    // Add Product
    public void addProduct(Product product) {

        if (product == null) {
            System.out.println("Invalid product!");
            return;
        }

        if (productsById.containsKey(product.getProductId())) {
            System.out.println("Product with id " +
                    product.getProductId() + " already exists");
            return;
        }

        products.add(product);
        productsById.put(product.getProductId(), product);

        System.out.println("Product added successfully!");
    }

    // Get All Products
    public ArrayList<Product> getAllProducts() {
        return new ArrayList<>(products);
    }

    // Find Product By ID using Optional
    public Optional<Product> findProductById(int productId) {
        return Optional.ofNullable(productsById.get(productId));
    }

    // Update Product
    public boolean updateProduct(Product updatedProduct) {

        if (updatedProduct == null) {
            System.out.println("Invalid product!");
            return false;
        }

        int productId = updatedProduct.getProductId();

        for (int i = 0; i < products.size(); i++) {

            if (products.get(i).getProductId() == productId) {

                products.set(i, updatedProduct);
                productsById.put(productId, updatedProduct);

                System.out.println("Product updated successfully!");
                return true;
            }
        }

        System.out.println("Product not found!");
        return false;
    }

    // Delete Product
    public boolean deleteProduct(int productId) {

        Product removedProduct = productsById.remove(productId);

        if (removedProduct == null) {
            System.out.println("Product not found!");
            return false;
        }

        products.remove(removedProduct);

        System.out.println("Product deleted successfully!");
        return true;
    }

    // Product Count
    public int getProductCount() {
        return products.size();
    }

    // Search Products By Name
    public ArrayList<Product> searchProductsByName(String keyword) {

        ArrayList<Product> matchingProducts = new ArrayList<>();

        if (keyword == null || keyword.trim().isEmpty()) {
            return matchingProducts;
        }

        String searchKeyword = keyword.trim().toLowerCase();

        for (int i = 0; i < products.size(); i++) {

            String productName = products.get(i).getProductName();

            if (productName != null &&
                    productName.toLowerCase().contains(searchKeyword)) {

                matchingProducts.add(products.get(i));
            }
        }

        return matchingProducts;
    }

    // Sort By Name
    public void sortProductsByName() {
        products.sort(Comparator.comparing(Product::getProductName));
    }

    // Sort By Price Ascending
    public void sortProductsByPrice() {
        products.sort(Comparator.comparingDouble(Product::getPrice));
    }

    // Sort By Price Descending
    public void sortProductsByPriceDescending() {
        products.sort(
                Comparator.comparingDouble(Product::getPrice).reversed()
        );
    }

    // Add Stock Movement
    public void addStockMovement(StockMovement movement) {

        if (movement == null) {
            return;
        }

        stockMovements.add(movement);
    }

    // Get All Stock Movements
    public LinkedList<StockMovement> getAllStockMovements() {
        return new LinkedList<>(stockMovements);
    }

    // Get Latest Stock Movement
    public StockMovement getLatestStockMovement() {
        return stockMovements.peekLast();
    }

    // Get All Categories
    public HashSet<String> getAllCategories() {

        HashSet<String> categories = new HashSet<>();

        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getCategory() != null) {
                categories.add(products.get(i).getCategory());
            }
        }

        return categories;
    }

    // Get Sorted Categories
    public TreeSet<String> getSortedCategories() {

        TreeSet<String> categories = new TreeSet<>();

        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getCategory() != null) {
                categories.add(products.get(i).getCategory());
            }
        }

        return categories;
    }

    // Check Whether Product Exists
    public boolean productExists(int productId) {
        return productsById.containsKey(productId);
    }

    // Remove Product By ID
    public Product removeProductById(int productId) {

        Product removedProduct = productsById.remove(productId);

        if (removedProduct == null) {
            return null;
        }

        products.remove(removedProduct);

        return removedProduct;
    }

    // Display Products From HashMap
    public void displayProductsFromMap() {

        for (Map.Entry<Integer, Product> entry :
                productsById.entrySet()) {

            System.out.println(
                    entry.getKey() + ": " +
                            entry.getValue().getProductName()
            );
        }
    }

    // Display Product Names From HashMap
    public void displayProductsNameFromMap() {

        for (Product product : productsById.values()) {
            System.out.println(product.getProductName());
        }
    }

    // Remove Low Price Products
    public void removeLowPriceProducts(double maxPrice) {

        Iterator<Product> iterator = products.iterator();

        while (iterator.hasNext()) {

            Product product = iterator.next();

            if (product.getPrice() < maxPrice) {

                System.out.println(
                        "Removed: " + product.getProductName()
                );

                iterator.remove();

                // Keep HashMap synchronized
                productsById.remove(product.getProductId());
            }
        }
    }

    // Sort By Quantity Ascending
    public void sortProductsByQuantity() {

        products.sort((p1, p2) ->
                Integer.compare(
                        p1.getQuantity(),
                        p2.getQuantity()
                )
        );
    }

    // Sort By Quantity Descending
    public void sortProductsByQuantityDescending() {

        products.sort(
                Comparator.comparingInt(Product::getQuantity).reversed()
        );
    }

    // Sort By Price And Quantity
    public void sortProductsByPriceAndQuantity() {

        products.sort(new Comparator<Product>() {

            @Override
            public int compare(Product p1, Product p2) {

                int priceResult = Double.compare(
                        p1.getPrice(),
                        p2.getPrice()
                );

                if (priceResult != 0) {
                    return priceResult;
                }

                return Integer.compare(
                        p1.getQuantity(),
                        p2.getQuantity()
                );
            }
        });
    }
}
