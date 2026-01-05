package com.project.bolg.controllers;

import com.project.bolg.DTOs.CategoryDto;
import com.project.bolg.DTOs.CreateCategoryRequest;
import com.project.bolg.domain.entity.Category;
import com.project.bolg.mappers.CategoryMapper;
import com.project.bolg.services.CategoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;


@RestController()
@RequestMapping("/api/v1/categories")
@RequiredArgsConstructor
public class CategoryController {
    private final CategoryService categoryService;
    private final CategoryMapper categoryMapper;

    @GetMapping
    public ResponseEntity<List<CategoryDto>> listCategories() {
        //todo
        List<CategoryDto> categorieDto = categoryService.listCategories().stream()
                .map(categoryMapper::toDto).toList();
        return ResponseEntity.ok(categorieDto);
    }

    @PostMapping()
    public ResponseEntity<CategoryDto> createCategory(@Valid @RequestBody CreateCategoryRequest createCategoryRequest) {
        Category categoryToCreate = categoryMapper.toEntity(createCategoryRequest);
        CategoryDto savedCategoryDto = categoryMapper.toDto(categoryService.createCategory(categoryToCreate));
        return ResponseEntity.status(HttpStatus.CREATED).body(savedCategoryDto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCategory(@PathVariable UUID id) {
        categoryService.deleteCategory(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
