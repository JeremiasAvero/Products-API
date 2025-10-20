package com.productsAPI.api.application.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.productsAPI.api.domain.ports.out.ProductRepositoryPort;
import com.productsAPI.api.domain.service.ProductService;

@Configuration
public class BeanConfig {
    @Bean
    ProductService productService(ProductRepositoryPort port)
    {
        return new ProductService(port);
    }
}
