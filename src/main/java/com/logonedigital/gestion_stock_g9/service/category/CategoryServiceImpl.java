package com.logonedigital.gestion_stock_g9.service.category;

import com.logonedigital.gestion_stock_g9.entities.Category;
import com.logonedigital.gestion_stock_g9.repository.CategoryRepo;
import org.springframework.stereotype.Service;
import com.logonedigital.gestion_stock_g9.exception.ResourceNotFoundException;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class CategoryServiceImpl implements CategoryService{

    private final CategoryRepo categoryRepo;

    public CategoryServiceImpl(CategoryRepo categoryRepo){
        this.categoryRepo = categoryRepo;
    }

    @Override
    public void createCategory(Category category) {
        category.setCreatedAt(new Date());
        this.categoryRepo.save(category);
    }

    @Override
    public List<Category> getCategories() {
        return this.categoryRepo.findAll();
    }

    @Override
    public Category getCategoryById(Integer categoryId) {

        Optional<Category> categoryOptional = this.categoryRepo.findById(categoryId);
        if (categoryOptional.isEmpty())
            throw new ResourceNotFoundException("La catégorie n'existe pas !");
        return categoryOptional.get();
    }

    @Override
    public void updateCategory(Integer categoryId, Category category) {
        Category categoryToUpdate = this.categoryRepo.findById(categoryId).orElseThrow(
                () ->new ResourceNotFoundException("La catégorie n'existe pas !")
        );
        categoryToUpdate.setName(category.getName());
        categoryToUpdate.setUpdatedAt(new Date());
        this.categoryRepo.saveAndFlush(categoryToUpdate);

    }

    @Override
    public void deleteCategory(Integer categoryId) {
        this.categoryRepo.deleteById(categoryId);

    }
}
