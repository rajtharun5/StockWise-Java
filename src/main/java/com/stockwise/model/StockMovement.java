
package com.stockwise.model;

import java.time.LocalDateTime;
import java.util.Objects;

public class StockMovement {

    private final int movementId;
    private final int productId;
    private final String movementType;
    private final int quantity;
    private final LocalDateTime dateTime;

    // Constructor
    public StockMovement(int movementId, int productId,
                         String movementType, int quantity,
                         LocalDateTime dateTime) {

        if (movementId <= 0) {
            throw new IllegalArgumentException("Movement ID must be positive!");
        }

        if (productId <= 0) {
            throw new IllegalArgumentException("Product ID must be positive!");
        }

        if (!"STOCK_IN".equals(movementType) &&
                !"STOCK_OUT".equals(movementType)) {
            throw new IllegalArgumentException("Invalid movement type!");
        }

        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive!");
        }

        this.movementId = movementId;
        this.productId = productId;
        this.movementType = movementType;
        this.quantity = quantity;
        this.dateTime = Objects.requireNonNull(dateTime, "Date and time cannot be null!");
    }

    // Getters
    public int getMovementId() {
        return movementId;
    }

    public int getProductId() {
        return productId;
    }

    public String getMovementType() {
        return movementType;
    }

    public int getQuantity() {
        return quantity;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    // Display Stock Movement Details
    @Override
    public String toString() {
        return "StockMovement{" +
                "movementId=" + movementId +
                ", productId=" + productId +
                ", movementType='" + movementType + '\'' +
                ", quantity=" + quantity +
                ", dateTime=" + dateTime +
                '}';
    }
}
