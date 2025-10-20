package com.sistemaFacturacion.EcommerceApi.domain.ports.in;

import com.sistemaFacturacion.EcommerceApi.domain.model.Product;

public interface CreateProductUseCase {
	Product save(Product product);
}
