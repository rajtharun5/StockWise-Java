
package com.stockwise;

import com.stockwise.model.Product;

public class ProductTest {

    public static void main(String[] args) {

        Product product = new Product(
                101,
                "Laptop",
                "Electronics",
                55000,
                20,
                5
        );

        System.out.println(product);

        System.out.println("Product Name: " + product.getProductName());

        product.setQuantity(15);

        System.out.println("Updated Quantity: " + product.getQuantity());
    }
}
