package com.johisa.api.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.johisa.api.model.Category;
import com.johisa.api.model.Product;
import com.johisa.api.repo.CategoryRepository;
import com.johisa.api.repo.ProductRepository;

@Service
@Transactional
public class ProductService {
    private final ProductRepository products;
    private final CategoryRepository categories;

    public ProductService(ProductRepository products, CategoryRepository categories) {
        this.products = products;
        this.categories = categories;
    }

    public List<Product> list() { return products.findAll(); }

    public Product get(Long id) {
        return products.findById(id).orElseThrow(() -> new IllegalArgumentException("Producto no encontrado"));
    }

    public Product create(Product p, Long categoryId) {
        if (products.existsBySku(p.getSku())) throw new IllegalArgumentException("SKU ya existe");
        if (categoryId != null) {
            Category c = categories.findById(categoryId).orElseThrow(() -> new IllegalArgumentException("Categoría no encontrada"));
            p.setCategory(c);
        }
        return products.save(p);
    }

    public Product update(Long id, Product data, Long categoryId) {
        Product p = get(id);
        if (data.getSku() != null && !data.getSku().equals(p.getSku()) && products.existsBySku(data.getSku()))
            throw new IllegalArgumentException("SKU ya existe");
        if (data.getSku() != null) p.setSku(data.getSku());
        if (data.getName() != null) p.setName(data.getName());
        if (data.getDescription() != null) p.setDescription(data.getDescription());
        if (data.getPrice() != null) p.setPrice(data.getPrice());
        if (data.getStock() != null) p.setStock(data.getStock());
        if (data.getActive() != null) p.setActive(data.getActive());
        if (data.getImageUrl() != null) p.setImageUrl(data.getImageUrl());
        if (categoryId != null) {
            Category c = categories.findById(categoryId).orElseThrow(() -> new IllegalArgumentException("Categoría no encontrada"));
            p.setCategory(c);
        }
        return products.save(p);
    }

    public void delete(Long id) { products.deleteById(id); }

    public Product adjustStock(Long id, int delta) {
        Product p = get(id);
        int newStock = p.getStock() + delta;
        if (newStock < 0) throw new IllegalArgumentException("Stock no puede ser negativo");
        p.setStock(newStock);
        return products.save(p);
    }
}
