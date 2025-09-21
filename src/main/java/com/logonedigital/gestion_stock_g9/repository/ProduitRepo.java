package com.logonedigital.gestion_stock_g9.repository;

import com.logonedigital.gestion_stock_g9.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProduitRepo extends JpaRepository<Product,Integer> {
}
