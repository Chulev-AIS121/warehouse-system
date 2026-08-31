package com.example.warehouse_system.Entity;

import jakarta.persistence.*;
import lombok.Getter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UuidGenerator;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column (name = "uuid")
    private UUID id; // есть только конструктор и гет
    @Column(nullable = false, name = "name")
    private String name; // есть гет и сет
    @Column(name = "owner_uuid", nullable = false)
    private UUID ownerUuid; // есть только конструкторм и гет
    @Column(nullable = false)
    private String article; // есть гет и сет
    private String description; // есть гет и сет
    @Column(nullable = false, precision = 10, scale = 2)
    private double price; // гет и сет
    @Column(name = "cost_price", precision = 10, scale = 2)
    private double costPrice;
    @Column(name = "unit", nullable = false)
    private String unit; // есть конструктор отдельно гет
    @Column(name = "category_uuid", nullable = false)
    private UUID categoryId; // есть констрктор гет и сет setCategoryId
    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt; // есть гет
    private LocalDateTime deletedAt; // есть гет

    public Product() {} // пустой конструктор для JPA

    public void setName(String name) {
        this.name = name;
    }
    public String getName ()
    {
        return name;
    }

    public Product( String name, String unit, UUID ownerUuid, UUID categoryId )
    {
        this.name = name;
        this.unit = unit;
        this.ownerUuid = ownerUuid;
        this.categoryId = categoryId;
    }
    public UUID getOwnerUuid ()
    {
        return ownerUuid;
    }

    public void setArticle (String article)
    {
        this.article = article;
    }
    public String getArticle ()
    {
        return article;
    }

    public void setDescription (String description)
    {
        this.description = description;
    }
    public String getDescription ()
    {
        return description;
    }

    public void setPrice (double price)
    {
        this.price = price;
    }
    public double getPrice ()
    {
        return price;
    }

    public void setCostPrice(double costPrice)
    {
        this.costPrice = costPrice;
    }
    public double getCostPrice()
    {
        return costPrice;
    }

    public String getUnit ()
    {
        return unit;
    }

    public void setCategoryId(UUID categoryId) {
        this.categoryId = categoryId;
    }
    public UUID getCategoryId() {
        return categoryId;
    }

    public LocalDateTime getCreatedAt()
    {
        return createdAt;
    }

    public void softDelete() {
        this.deletedAt = LocalDateTime.now();
    }
    public LocalDateTime getDeletedAt()
    {
        return deletedAt;
    }

}
