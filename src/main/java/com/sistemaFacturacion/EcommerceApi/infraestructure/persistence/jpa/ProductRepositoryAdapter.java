package com.sistemaFacturacion.EcommerceApi.infraestructure.persistence.jpa;

import com.sistemaFacturacion.EcommerceApi.domain.model.Product;
import com.sistemaFacturacion.EcommerceApi.domain.ports.out.ProductRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Repository
@RequiredArgsConstructor
public class ProductRepositoryAdapter implements ProductRepositoryPort {
    private final SpringDataProductRepository jpa;

    private static Product toDomain(ProductEntity e){
        return Product.builder()
                .id(e.getId())
                .name(e.getDescription())
                .description(e.getDescription())
                .price(e.getPrice())
                .stock(e.getStock())
                .build();
    }

    private static ProductEntity toEntity(Product d) {
        return ProductEntity.builder()
                .id(d.getId())
                .name(d.getName())
                .description(d.getDescription())
                .price(d.getPrice())
                .stock(d.getStock())
                .build();
    }

    @Override
    public Product save(Product product) {
        ProductEntity saved = jpa.save(toEntity(product));
        return toDomain(saved);
    }

    @Override
    public Optional<Product> findById(UUID id) {
        return jpa.findById(id).map(ProductRepositoryAdapter::toDomain);
    }

    @Override
    public void deleteById(UUID id) {
        jpa.deleteById(id);
    }

    @Override
    public boolean existsByNameIgnoreCase(String name) {
        return jpa.existsByNameIgnoreCase(name);
    }

    @Override
    public List<Product> search(String q, int page, int size) {
        return jpa.search(q, PageRequest.of(page, size))
                .stream().map(ProductRepositoryAdapter::toDomain).collect(Collectors.toList());
    }
}
