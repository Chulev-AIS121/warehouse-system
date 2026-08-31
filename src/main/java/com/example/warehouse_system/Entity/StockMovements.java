package com.example.warehouse_system.Entity;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
public class StockMovements {
    @Id
    @GeneratedValue (strategy = GenerationType.UUID)
    @Column(name = "uuid", nullable = false)
    private UUID uuid;
    @Column(name = "owner_uuid", nullable = false)
    private UUID ownerUuid;
    @Column(name = "product_uuid", nullable = false)
    private UUID productUuid;
    @Column(name = "location_uuid")
    private UUID locationUuid;
    @Column(name = "quantity", nullable = false)
    private int quantity;
    @Column(name = "type", nullable = false)
    private String type; // INCOME, OUTCOME, TRANSFER, INVENTORY
    @Column(name = "user_uuid", nullable = false)
    private UUID userUuid;
    @Column (name = "comment")
    private String comment;
    @Column(name = "sale_price", precision = 10, scale = 2)
    private double salePrice;
    @Column(name = "cost_price_at_sale", precision = 10, scale = 2)
    private double costPriceAtSale;
    @CreationTimestamp
    @Column (name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    public StockMovements () {}

    public StockMovements (UUID ownerUuid, UUID productUuid, UUID locationUuid, int quantity, UUID userUuid, String type) // возможно нужно будет добавить объект type
    {
        this.ownerUuid = ownerUuid;
        this.productUuid = productUuid;
        this.locationUuid = locationUuid;
        this.quantity = quantity;
        this.userUuid = userUuid;
        this.type = type;
    }

    public UUID getUuid() {
        return uuid;
    }

    public UUID getOwnerUuid() {
        return ownerUuid;
    }

    public UUID getProductUuid() {
        return productUuid;
    }

    public UUID getLocationUuid() {
        return locationUuid;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getType() {
        return type;
    }

    public UUID getUserUuid() {
        return userUuid;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }
    public String getComment() {
        return comment;
    }
    public double getSalePrice()
    {
        return salePrice;
    }
    public void setSalePrice(double salePrice)
    {
        this.salePrice = salePrice;
    }

    public double getCostPriceAtSale()
    {
        return costPriceAtSale;
    }
    public void setCostPriceAtSale(double costPriceAtSale)
    {
        this.costPriceAtSale = costPriceAtSale;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
