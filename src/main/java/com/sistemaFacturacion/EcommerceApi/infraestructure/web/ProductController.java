package com.sistemaFacturacion.EcommerceApi.infraestructure.web;

import com.sistemaFacturacion.EcommerceApi.domain.model.Product;
import com.sistemaFacturacion.EcommerceApi.domain.service.ProductService;
import com.sistemaFacturacion.EcommerceApi.infraestructure.web.dto.CreateProductRequest;
import com.sistemaFacturacion.EcommerceApi.infraestructure.web.dto.ProductResponse;
import com.sistemaFacturacion.EcommerceApi.infraestructure.web.dto.UpdateProductRequest;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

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

