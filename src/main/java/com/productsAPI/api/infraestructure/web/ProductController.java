package com.productsAPI.api.infraestructure.web;

import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.productsAPI.api.domain.model.Product;
import com.productsAPI.api.domain.service.ProductService;
import com.productsAPI.api.infraestructure.web.dto.CreateProductRequest;
import com.productsAPI.api.infraestructure.web.dto.ProductResponse;
import com.productsAPI.api.infraestructure.web.dto.UpdateProductRequest;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Tag(name = "Products", description = "Endpoints de productos")
@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
@Validated
public class ProductController {
    private final ProductService service;

    @PostMapping
    @Transactional
    public ResponseEntity<ProductResponse> create(@Valid @RequestBody CreateProductRequest req){
        Product created = service.create(req.getName(), req.getDescription(), req.getPrice(), req.getStock());
        return ResponseEntity.ok(ProductMapper.toResponse(created));
    }


    @GetMapping("/{id}")
    public ResponseEntity<ProductResponse> get(@PathVariable UUID id){
        return ResponseEntity.ok(ProductMapper.toResponse(service.get(id)));
    }

    @PutMapping("/{id}")
    @Transactional
    public ResponseEntity<ProductResponse> update(@PathVariable UUID id,
                                                  @Valid @RequestBody UpdateProductRequest req){
        Product updated = service.update(id, req.getName(), req.getDescription(), req.getPrice(), req.getStock());
        return ResponseEntity.ok(ProductMapper.toResponse(updated));

    }
    @DeleteMapping("/{id}")
    @Transactional
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public List<ProductResponse> search(@RequestParam(defaultValue = "") String q,
                                        @RequestParam(defaultValue = "0") int page,
                                        @RequestParam(defaultValue = "20") int size) {
        return service.search(q, page, size).stream()
                .map(ProductMapper::toResponse)
                .collect(Collectors.toList());
    }

}

