package com.johisa.api.controller;

import static com.johisa.api.controller.dto.CategoryDtos.*;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.johisa.api.model.Category;
import com.johisa.api.service.CategoryService;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    private final CategoryService service;
    public CategoryController(CategoryService service) { this.service = service; }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping
    public List<Category> list() { return service.list(); }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/{id}")
    public Category get(@PathVariable Long id) { return service.get(id); }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ResponseEntity<Category> create(@Validated @RequestBody Create req) {
        Category c = new Category();
        c.setName(req.name);
        c.setDescription(req.description);
        Category saved = service.create(c);
        return ResponseEntity.created(URI.create("/api/categories/" + saved.getId())).body(saved);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public Category update(@PathVariable Long id, @RequestBody Update req) {
        Category c = new Category();
        c.setName(req.name);
        c.setDescription(req.description);
        return service.update(id, c);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
