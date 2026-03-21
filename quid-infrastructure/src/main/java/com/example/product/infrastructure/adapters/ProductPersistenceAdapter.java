package com.example.product.infrastructure.adapters;

import com.example.product.domain.Product;
import com.example.product.domain.port.ProductRepository;
import com.example.product.infrastructure.jpa.ProductJpaEntity;
import com.example.product.infrastructure.jpa.SpringDataProductRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
public class ProductPersistenceAdapter implements ProductRepository {
    private final SpringDataProductRepository repository;

    public ProductPersistenceAdapter(SpringDataProductRepository repository) {
        this.repository = repository;
    }

    @Override
    public Product save(Product product) {
        ProductJpaEntity entity = new ProductJpaEntity(product.getId(), product.getName(), product.getPrice());
        ProductJpaEntity saved = repository.save(entity);
        return new Product(saved.getId(), saved.getName(), saved.getPrice());
    }

    @Override
    public Optional<Product> findById(Long id) {
        return repository.findById(id).map(e -> new Product(e.getId(), e.getName(), e.getPrice()));
    }

    @Override
    public List<Product> findAll() {
        return repository.findAll().stream().map(e -> new Product(e.getId(), e.getName(), e.getPrice())).collect(Collectors.toList());
    }

    @Override
    public void deleteById(Long id) {
        repository.deleteById(id);
    }
}
