
package com.stockwise.service;

import com.stockwise.model.Product;
import com.stockwise.repository.InventoryRepository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeSet;
import java.util.Objects;

public class ReportService {

    private final InventoryRepository inventoryRepository;

    public ReportService(InventoryRepository inventoryRepository) {
        this.inventoryRepository = Objects.requireNonNull(
                inventoryRepository,
                "InventoryRepository cannot be null!"
        );
    }

    // Get Total Number of Products
    public int getTotalProducts() {
        return inventoryRepository.getProductCount();
    }

    // Get Total Inventory Quantity
    public long getTotalQuantity() {

        long totalQuantity = 0;

        ArrayList<Product> products =
                inventoryRepository.getAllProducts();

        for (Product product : products) {
            totalQuantity += product.getQuantity();
        }

        return totalQuantity;
    }

    // Calculate Total Inventory Value
    public double getTotalInventoryValue() {

        double totalValue = 0;

        ArrayList<Product> products =
                inventoryRepository.getAllProducts();

        for (Product product : products) {
            totalValue += product.getPrice() * product.getQuantity();
        }

        return totalValue;
    }

    // Get Low Stock Products
    public ArrayList<Product> getLowStockProducts() {

        ArrayList<Product> lowStockProducts = new ArrayList<>();

        ArrayList<Product> products =
                inventoryRepository.getAllProducts();

        for (Product product : products) {

            if (product.getQuantity() <= product.getMinimumStock()) {
                lowStockProducts.add(product);
            }
        }

        return lowStockProducts;
    }

    // Get Products Grouped By Category
    public HashMap<String, ArrayList<Product>> getProductsByCategory() {

        HashMap<String, ArrayList<Product>> categoryMap =
                new HashMap<>();

        ArrayList<Product> products =
                inventoryRepository.getAllProducts();

        for (Product product : products) {

            String category = product.getCategory();

            if (category == null) {
                category = "Uncategorized";
            }

            if (!categoryMap.containsKey(category)) {
                categoryMap.put(category, new ArrayList<>());
            }

            categoryMap.get(category).add(product);
        }

        return categoryMap;
    }

    // Get All Categories In Sorted Order
    public TreeSet<String> getSortedCategories() {
        return inventoryRepository.getSortedCategories();
    }

    // Get Products Sorted By Name
    public ArrayList<Product> getProductsSortedByName() {

        inventoryRepository.sortProductsByName();

        return inventoryRepository.getAllProducts();
    }

    // Get Products Sorted By Price
    public ArrayList<Product> getProductsSortedByPrice() {

        inventoryRepository.sortProductsByPrice();

        return inventoryRepository.getAllProducts();
    }
}
