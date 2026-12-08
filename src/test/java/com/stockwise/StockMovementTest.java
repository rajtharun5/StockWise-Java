
package com.stockwise;

import com.stockwise.model.StockMovement;
import java.time.LocalDateTime;

public class StockMovementTest {

    public static void main(String[] args) {

        StockMovement movement = new StockMovement(
                1,
                101,
                "STOCK_IN",
                10,
                LocalDateTime.now()
        );

        System.out.println(movement);

        System.out.println("Movement Type: " + movement.getMovementType());

        System.out.println("Quantity: " + movement.getQuantity());
    }
}
