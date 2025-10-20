package com.sistemaFacturacion.EcommerceApi.infraestructure.persistence.jpa;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.UUID;

public interface SpringDataProductRepository extends JpaRepository<ProductEntity, UUID> {
    boolean existsByNameIgnoreCase(String name);

    @Query("""
             select p from ProductEntity p
                       where (:q is null or :q = ''
                              or lower(p.name) like lower(concat('%', :q, '%'))
                              or lower(p.description) like lower(concat('%', :q, '%')))
            """)
    List<ProductEntity> search(String q, Pageable pageable);
}
