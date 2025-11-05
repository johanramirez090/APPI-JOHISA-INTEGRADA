package com.johisa.api.controller;

import static com.johisa.api.controller.dto.ProductDtos.*;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.johisa.api.model.Category;
import com.johisa.api.model.Product;
import com.johisa.api.service.ProductService;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService service;
    public ProductController(ProductService service) { this.service = service; }

    @GetMapping
    public List<Product> list() { return service.list(); }

    @GetMapping("/{id}")
    public Product get(@PathVariable Long id) { return service.get(id); }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ResponseEntity<Product> create(@Validated @RequestBody Create req) {
        Product p = new Product();
        p.setSku(req.sku);
        p.setName(req.name);
        p.setDescription(req.description);
        p.setPrice(req.price);
        p.setStock(req.stock);
        p.setActive(req.active == null ? true : req.active);
        p.setImageUrl(req.imageUrl);
        Product saved = service.create(p, req.categoryId);
        return ResponseEntity.created(URI.create("/api/products/" + saved.getId())).body(saved);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public Product update(@PathVariable Long id, @RequestBody Update req) {
        Product data = new Product();
        data.setSku(req.sku);
        data.setName(req.name);
        data.setDescription(req.description);
        data.setPrice(req.price);
        data.setStock(req.stock);
        data.setActive(req.active);
        data.setImageUrl(req.imageUrl);
        return service.update(id, data, req.categoryId);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PatchMapping("/{id}/stock")
    public Product stock(@PathVariable Long id, @RequestParam int delta) {
        return service.adjustStock(id, delta);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
