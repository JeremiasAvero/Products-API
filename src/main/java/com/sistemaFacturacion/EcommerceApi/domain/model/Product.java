package com.sistemaFacturacion.EcommerceApi.domain.model;

import java.math.BigDecimal;
import java.util.UUID;

import jakarta.persistence.Entity;
import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class Product {
	private UUID id; 
	private String name;
	private String description; 
	private BigDecimal price; 
	private Integer stock;
	
	private Product withId(UUID newId) {
		return toBuilder().id(newId).build();
	}
	
	@Builder(toBuilder = true)
	private Product (UUID id, String name, String description, BigDecimal price, Integer stock) {
		if(name == null || name.isBlank()) throw new IllegalArgumentException("name is required");
		if(price == null || price.compareTo(BigDecimal.valueOf(0.01)) < 0)
			throw new IllegalArgumentException("price must be >= 0.01");
		if(stock == null || stock < 0 ) throw new IllegalArgumentException("stokc must be > 0");

		this.id = id;
		this.name = name;
		this.description = description;
		this.price = price;
		this.stock = stock;
	}}


