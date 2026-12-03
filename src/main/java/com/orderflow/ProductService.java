package com.orderflow;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ProductService {

    private final List<Product> products = new ArrayList<>();

    public void addProduct(Product product){
        products.add(product);
    }

    public List<Product> getAllProducts(){
        return products;
    }

    public Optional<Product> getProductById(Long id){
        return products.stream()
                .filter(product -> product.getId().equals(id))
                .findFirst();
    }

    public boolean updateProduct(Long id, Product updatedProduct){
        Optional<Product> result = getProductById(id);

        if (result.isPresent()){
            Product product = result.get();

            product.setName(updatedProduct.getName());
            product.setPrice(updatedProduct.getPrice());
            product.setStockQuantity(updatedProduct.getStockQuantity());

            return true;
        }
        return false;
    }

    public boolean deleteProduct(Long id){
        Optional<Product> result = getProductById(id);

        if (result.isPresent()){
            products.remove(result.get());
            return true;
        }

        return false;
    }
}
