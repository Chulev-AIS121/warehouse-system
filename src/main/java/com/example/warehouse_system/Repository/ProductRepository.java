package com.example.warehouse_system.Repository;

import com.example.warehouse_system.Entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ProductRepository extends JpaRepository<Product, UUID> {

    boolean existsByArticle(String article);
    boolean existsByArticleAndOwnerUuid(String article, UUID ownerUuid);

    List<Product> findByOwnerUuid(UUID ownerUuid);
    List<Product> findByArticle(String article);
    List<Product> findByNameContainingIgnoreCase(String name);
    List<Product> findByCategoryUuid (UUID categoryUuid);

    List<Product> findByOwnerUuidOrderByNameAscCreatedAtDesc (UUID ownerUuid);
    List<Product> findByOwnerUuidOrderByCreatedAtDesc (UUID ownerUuid);
    List<Product> findByPriceBetween(double manPrice, double maxPrice);

}
