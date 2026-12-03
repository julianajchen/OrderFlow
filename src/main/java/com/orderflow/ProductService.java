package com.orderflow;

import java.util.ArrayList;
import java.util.List;

public class ProductService {

    private final List<Product> products = new ArrayList<>();

    public void addProduct(Product product){
        products.add(product);
    }
}
