package com.sistemaFacturacion.EcommerceApi.infraestructure.web.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor  @Builder
public class CreateProductRequest {
    @NotBlank(message = "name is required")
    private String name;

    @Size   (max = 2000)
    private String description;

    @NotNull
    @DecimalMin(value = "0.01")
    @Digits(integer = 12, fraction = 2)
    private BigDecimal price;

    @NotNull @Min(0)
    private Integer stock;
}
