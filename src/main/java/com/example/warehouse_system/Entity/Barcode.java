package com.example.warehouse_system.Entity;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
public class Barcode {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "uuid")
    private UUID uuid;
    @Column(name = "owner_uuid", nullable = false)
    private UUID ownerUuid;
    @Column (name = "product_owner", nullable = false)
    private UUID productUuid;
    @Column(name = "code", nullable = false )
    private String code;
    @Column(name = "type")
    private String type;
    @Column(name = "marketplace")
    private UUID marketplace; // нужна таблица с маркетплейсами
    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    public Barcode () { }
    public Barcode (String code, UUID ownerUuid, UUID productUuid)
    {
        this.code = code;
        this.ownerUuid = ownerUuid;
        this.productUuid = productUuid;
    }

    public UUID getOwnerUuid ()
    {
        return ownerUuid;
    }

    public UUID getProductUuid()
    {
        return productUuid;
    }

    public String getCode ()
    {
        return code;
    }

    public void setType ( String type)
    {
        this.type = type;
    }
    public String getType ()
    {
        return type;
    }

    public void setMarketplace (UUID marketplace)
    {
        this.marketplace = marketplace;
    }
    public UUID getMarketplace ()
    {
        return marketplace;
    }

    public LocalDateTime getCreatedAt ()
    {
        return createdAt;
    }
}
