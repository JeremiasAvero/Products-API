package com.sistemaFacturacion.EcommerceApi.infraestructure.web;

import com.sistemaFacturacion.EcommerceApi.domain.model.Product;
import com.sistemaFacturacion.EcommerceApi.infraestructure.web.dto.ProductResponse;
import lombok.experimental.UtilityClass;

@UtilityClass
public class ProductMapper {
    public ProductResponse toResponse(Product p){
        return ProductResponse.builder()
                .id(p.getId())
                .name(p.getName())
                .description(p.getDescription())
                .price(p.getPrice())
                .stock(p.getStock())
                .build();
    }
}
