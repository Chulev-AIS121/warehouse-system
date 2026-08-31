package com.example.warehouse_system.Entity;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
public class ProductionBatches {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "uuid", updatable = false)
    private UUID uuid;

    @Column(name = "product_uuid", nullable = false)
    private UUID productUuid;

    @Column(name = "quantity", nullable = false)
    private Integer quantity;

    @Column(name = "material_cost", precision = 10, scale = 2)
    private BigDecimal materialCost;

    @Column(name = "overhead_cost", precision = 10, scale = 2)
    private BigDecimal overheadCost;

    @CreationTimestamp
    @Column(name = "produced_at", updatable = false)
    private LocalDateTime producedAt;

    // Конструкторы
    public ProductionBatches() {}

    public ProductionBatches(UUID productUuid, Integer quantity, BigDecimal materialCost, BigDecimal overheadCost) {
        this.productUuid = productUuid;
        this.quantity = quantity;
        this.materialCost = materialCost;
        this.overheadCost = overheadCost;
    }

    // Геттеры (сеттеры только для изменяемых)
    public UUID getUuid() { return uuid; }
    public UUID getProductUuid() { return productUuid; }
    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }
    public BigDecimal getMaterialCost() { return materialCost; }
    public void setMaterialCost(BigDecimal materialCost) { this.materialCost = materialCost; }
    public BigDecimal getOverheadCost() { return overheadCost; }
    public void setOverheadCost(BigDecimal overheadCost) { this.overheadCost = overheadCost; }
    public LocalDateTime getProducedAt() { return producedAt; }
}