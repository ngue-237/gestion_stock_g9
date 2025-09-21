package com.logonedigital.gestion_stock_g9.service.product;

import com.logonedigital.gestion_stock_g9.entities.Product;

import java.util.List;

public interface ProduitService {
    void createProduct(Product product);
    List<Product> getAllProducts();
    Product getProductById(Integer idProduct);
    void updateProduct(Integer idProduct, Product product);
    void deleteProduct(Integer idProduct);
}
