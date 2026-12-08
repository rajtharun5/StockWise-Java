
package com.stockwise.service;

import com.stockwise.model.Product;
import com.stockwise.model.StockMovement;
import com.stockwise.repository.InventoryRepository;

import java.time.LocalDateTime;
import java.util.LinkedList;
import java.util.Objects;
import java.util.Optional;

public class StockService {

    private final InventoryRepository inventoryRepository;

    private int movementIdCounter = 1;

    public StockService(InventoryRepository inventoryRepository) {
        this.inventoryRepository = Objects.requireNonNull(
                inventoryRepository,
                "InventoryRepository cannot be null!"
        );
    }

    // Stock In
    public boolean stockIn(int productId, int quantity) {

        if (productId <= 0 || quantity <= 0) {
            System.out.println("Invalid product ID or quantity!");
            return false;
        }

        Optional<Product> optionalProduct =
                inventoryRepository.findProductById(productId);

        if (optionalProduct.isEmpty()) {
            System.out.println("Product not found!");
            return false;
        }

        Product product = optionalProduct.get();

        if (quantity > Integer.MAX_VALUE - product.getQuantity()) {
            System.out.println("Stock quantity exceeds the maximum allowed value!");
            return false;
        }

        if (movementIdCounter == Integer.MAX_VALUE) {
            System.out.println("Movement ID limit reached!");
            return false;
        }

        StockMovement movement = new StockMovement(
                movementIdCounter,
                productId,
                "STOCK_IN",
                quantity,
                LocalDateTime.now()
        );

        product.setQuantity(product.getQuantity() + quantity);

        inventoryRepository.addStockMovement(movement);
        movementIdCounter++;

        System.out.println("Stock added successfully!");
        return true;
    }

    // Stock Out
    public boolean stockOut(int productId, int quantity) {

        if (productId <= 0 || quantity <= 0) {
            System.out.println("Invalid product ID or quantity!");
            return false;
        }

        Optional<Product> optionalProduct =
                inventoryRepository.findProductById(productId);

        if (optionalProduct.isEmpty()) {
            System.out.println("Product not found!");
            return false;
        }

        Product product = optionalProduct.get();

        if (product.getQuantity() < quantity) {
            System.out.println("Insufficient stock!");
            return false;
        }

        if (movementIdCounter == Integer.MAX_VALUE) {
            System.out.println("Movement ID limit reached!");
            return false;
        }

        StockMovement movement = new StockMovement(
                movementIdCounter,
                productId,
                "STOCK_OUT",
                quantity,
                LocalDateTime.now()
        );

        product.setQuantity(product.getQuantity() - quantity);

        inventoryRepository.addStockMovement(movement);
        movementIdCounter++;

        System.out.println("Stock removed successfully!");
        return true;
    }

    // Get All Stock Movements
    public LinkedList<StockMovement> getAllStockMovements() {
        return inventoryRepository.getAllStockMovements();
    }

    // Get Latest Stock Movement
    public StockMovement getLatestStockMovement() {
        return inventoryRepository.getLatestStockMovement();
    }
}
