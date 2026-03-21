package com.example.product.exposition.controller;

import com.example.product.application.service.ProductService;
import com.example.product.domain.Product;
import com.example.product.exposition.dto.ProductDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<ProductDTO> create(@RequestBody ProductDTO dto) {
        Product product = new Product(null, dto.getName(), dto.getPrice());
        Product created = service.create(product);
        ProductDTO out = new ProductDTO(created.getId(), created.getName(), created.getPrice());
        return ResponseEntity.created(URI.create("/api/products/" + created.getId())).body(out);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductDTO> get(@PathVariable Long id) {
        return service.getById(id)
                .map(p -> ResponseEntity.ok(new ProductDTO(p.getId(), p.getName(), p.getPrice())))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping
    public List<ProductDTO> list() {
        return service.listAll().stream().map(p -> new ProductDTO(p.getId(), p.getName(), p.getPrice())).collect(Collectors.toList());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
