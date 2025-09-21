package com.logonedigital.gestion_stock_g9.service.category;

import com.logonedigital.gestion_stock_g9.entities.Category;

import java.util.List;

public interface CategoryService {
    void createCategory(Category category);
    List<Category> getCategories();
    Category getCategoryById(Integer categoryId);
    void updateCategory(Integer categoryId, Category category);
    void deleteCategory(Integer categoryId);
}
