package com.project.bolg.services;

import com.project.bolg.DTOs.CreateCategoryRequest;
import com.project.bolg.domain.entity.Category;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.UUID;

public interface CategoryService {
    List<Category> listCategories();

    Category createCategory(Category category);

    void deleteCategory(UUID id);

    Category getCategoryById(UUID id);
}
