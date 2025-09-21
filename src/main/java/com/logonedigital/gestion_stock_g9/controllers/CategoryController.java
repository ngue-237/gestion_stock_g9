package com.logonedigital.gestion_stock_g9.controllers;

import com.logonedigital.gestion_stock_g9.entities.Category;
import com.logonedigital.gestion_stock_g9.service.category.CategoryService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "api/v1/categories")
public class CategoryController {
    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @PostMapping(path = "/create")
    public ResponseEntity<String> createCategory(@RequestBody @Valid Category category){
        this.categoryService.createCategory(category);
        return ResponseEntity.status(201).body("Category created !");
    }

    @GetMapping(path = "/get_all")
    public ResponseEntity<List<Category>> getAllCategories(){
        return ResponseEntity.status(200).body(this.categoryService.getCategories());
    }

    @GetMapping(path = "/get_by_id/{id}")
    public ResponseEntity<Category> getCategory(@PathVariable Integer id){
        return ResponseEntity.status(200).body(this.categoryService.getCategoryById(id));
    }

    @PutMapping(path = "/update/{id}")
    public ResponseEntity<String> updateCategory(@RequestBody Category category, @PathVariable Integer id){
        this.categoryService.updateCategory(id, category);
        return ResponseEntity.status(202).body("Updated successfully !");

    }

    @DeleteMapping(path = "/delete/{id}")
    public ResponseEntity<String> deletedSuccessfully(@PathVariable Integer id){
        this.categoryService.deleteCategory(id);
        return ResponseEntity.status(202).body("Deleted successfully");
    }
}
