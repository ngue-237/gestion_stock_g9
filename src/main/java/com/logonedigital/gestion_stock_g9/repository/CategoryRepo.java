package com.logonedigital.gestion_stock_g9.repository;

import com.logonedigital.gestion_stock_g9.entities.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoryRepo extends JpaRepository<Category, Integer> {
}
