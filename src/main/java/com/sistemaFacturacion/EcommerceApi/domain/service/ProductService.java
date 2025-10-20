package com.sistemaFacturacion.EcommerceApi.domain.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

import com.sistemaFacturacion.EcommerceApi.domain.exception.ProductNotFoundException;
import com.sistemaFacturacion.EcommerceApi.domain.model.Product;
import com.sistemaFacturacion.EcommerceApi.domain.ports.out.ProductRepositoryPort;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class ProductService {
	private final ProductRepositoryPort repo;
	
	public Product create(
			String name, 
			String description,
			BigDecimal price,
			Integer stock) {
		if(repo.existsByNameIgnoreCase(name)) {
			throw new IllegalArgumentException("Product name already exists");
		}
		
		Product toSave = Product.builder().name(name).description(description).price(price).stock(stock).build();
		return repo.save(toSave);
	}
	
	public Product update(UUID id, String name, String description, BigDecimal price,Integer stock ) {
		 Product current = repo.findById(id).orElseThrow(() -> new ProductNotFoundException(id));
		 Product updated = current.toBuilder()
	                .name(name)
	                .description(description)
	                .price(price)
	                .stock(stock)
	                .build();
	        return repo.save(updated);
	}
	public Product get(UUID id) {
        return repo.findById(id).orElseThrow(() -> new ProductNotFoundException(id));
    }

    public void delete(UUID id) { repo.deleteById(id); }

    public List<Product> search(String q, int page, int size) {
        return repo.search(q, page, size);
    }
}
