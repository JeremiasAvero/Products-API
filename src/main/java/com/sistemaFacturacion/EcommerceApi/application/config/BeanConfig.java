package com.sistemaFacturacion.EcommerceApi.application.config;

import com.sistemaFacturacion.EcommerceApi.domain.ports.out.ProductRepositoryPort;
import com.sistemaFacturacion.EcommerceApi.domain.service.ProductService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfig {
    @Bean
    ProductService productService(ProductRepositoryPort port)
    {
        return new ProductService(port);
    }
}
