package com.sda.shopzilla.shopzilla.service.product;

import com.sda.shopzilla.shopzilla.entities.Product;
import com.sda.shopzilla.shopzilla.utils.ProductListFilter;

import java.util.List;
import java.util.UUID;

public interface ProductService {
    List<Product> getFeaturedProducts();
    List<Product> getRecentProducts();
    List<Product> getProducts(ProductListFilter filter);
    void createDummyProducts();
    Product getProductById(String id);
    List<Product> findAll();

    UUID save(SaveProductRequest request);
}
