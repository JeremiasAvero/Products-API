package com.sistemaFacturacion.EcommerceApi.infraestructure.persistence.jpa;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.UuidGenerator;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "products", indexes = @Index(name = "uk_products_name", columnList = "name", unique = true))
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductEntity {
    @Id
    @UuidGenerator
    @Column(columnDefinition = "BINARY(16)")
    private UUID id;

    @Column(nullable = false, unique = false)
    private String name;

    @Column(length = 2000)
    private String description;

    @Column(nullable = false,precision = 14, scale = 2)
    private BigDecimal price;

    @Column(nullable = false)
    private  Integer stock;
}
