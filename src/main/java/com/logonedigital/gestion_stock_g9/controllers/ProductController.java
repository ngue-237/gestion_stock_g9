package com.logonedigital.gestion_stock_g9.controllers;

import com.logonedigital.gestion_stock_g9.entities.Product;
import com.logonedigital.gestion_stock_g9.service.product.ProduitService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "api/v1/products")
public class ProductController {

    private final ProduitService produitService;

    public ProductController(ProduitService produitService) {
        this.produitService = produitService;
    }

    @PostMapping(path = "/create")
    public ResponseEntity<String> createProduct(@RequestBody Product product){
        this.produitService.createProduct(product);
        return ResponseEntity.status(202).body("Product created successfully !");
    }
}
