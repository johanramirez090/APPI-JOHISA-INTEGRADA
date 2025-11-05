package com.johisa.api.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.johisa.api.model.Category;
import com.johisa.api.repo.CategoryRepository;

@Service
@Transactional
public class CategoryService {
    private final CategoryRepository categories;
    public CategoryService(CategoryRepository categories) { this.categories = categories; }

    public List<Category> list() { return categories.findAll(); }

    public Category get(Long id) {
        return categories.findById(id).orElseThrow(() -> new IllegalArgumentException("Categoría no encontrada"));
    }

    public Category create(Category c) {
        if (categories.existsByName(c.getName())) throw new IllegalArgumentException("Nombre de categoría duplicado");
        return categories.save(c);
    }

    public Category update(Long id, Category data) {
        Category c = get(id);
        if (data.getName() != null) c.setName(data.getName());
        if (data.getDescription() != null) c.setDescription(data.getDescription());
        return categories.save(c);
    }

    public void delete(Long id) { categories.deleteById(id); }
}
