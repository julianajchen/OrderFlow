package com.orderflow;

import java.math.BigDecimal;
import java.sql.SQLOutput;
import java.util.Optional;

public class Main {
    public static void main(String[] args) {
        ProductService productService = new ProductService();

        Product product = new Product(1L, "Keyboard", new BigDecimal("199.90"), 10);

        productService.addProduct(product);

        /**for (Product p: productService.getAllProducts()){
            System.out.println("ID: " + p.getId());
            System.out.println("Name: " + p.getName());
            System.out.println("Price: " + p.getPrice());
            System.out.println("Stock: " + p.getStockQuantity());
        }

        Optional<Product> result = productService.getProductById(2L);

        result.ifPresent(product1 -> System.out.println("Found: " + product.getName()));
        **/

        Product updatedProduct = new Product(
                1L,
                "Mechanical Keyboard",
                new BigDecimal("249.9"),
                15
        );

        boolean updated = productService.updateProduct(1L, updatedProduct);

        System.out.println("Updated: " + updated);

        boolean deleted = productService.deleteProduct(1L);

        System.out.println("Deleted: " + deleted);

    }


}