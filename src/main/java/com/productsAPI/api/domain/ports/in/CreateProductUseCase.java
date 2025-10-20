package com.productsAPI.api.domain.ports.in;

import com.productsAPI.api.domain.model.Product;

public interface CreateProductUseCase {
	Product save(Product product);
}
