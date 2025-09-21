package com.logonedigital.gestion_stock_g9.service.product;

import com.logonedigital.gestion_stock_g9.entities.Product;
import com.logonedigital.gestion_stock_g9.repository.ProduitRepo;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class ProductServiceImpl implements ProduitService {

    private final ProduitRepo produitRepo;

    public ProductServiceImpl(ProduitRepo produitRepo) {
        this.produitRepo = produitRepo;
    }

    @Override
    public void createProduct(Product product) {
        product.setCreatedAt(new Date());
        this.produitRepo.save(product);
    }

    @Override
    public List<Product> getAllProducts() {
        return this.produitRepo.findAll();
    }

    @Override
    public Product getProductById(Integer idProduct) {
        return this.produitRepo.findById(idProduct).get();
    }

    @Override
    public void updateProduct(Integer idProduct, Product product) {
        Product prodcutToUpdate = this.produitRepo.findById(idProduct).get();

        prodcutToUpdate.setName(product.getName());
        prodcutToUpdate.setDescription(product.getDescription());
        prodcutToUpdate.setPrice(product.getPrice());
        prodcutToUpdate.setUpdatedAt(new Date());

        this.produitRepo.saveAndFlush(prodcutToUpdate);
    }

    @Override
    public void deleteProduct(Integer idProduct) {
        this.produitRepo.deleteById(idProduct);
    }
}
