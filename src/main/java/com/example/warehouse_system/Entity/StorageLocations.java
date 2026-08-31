package com.example.warehouse_system.Entity;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
public class StorageLocations {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column (name = "uuid", nullable = false)
    private UUID uuid;
    @Column(name = "owner_uuid", nullable = false)
    private UUID ownerUuid;
    @Column(name = "product_uuid")
    private UUID productUuid;
    @Column(name = "name", nullable = false)
    private String name;
    @Column(name = "parent_uuid")
    private UUID parentUuid;
    @Column(name = "barcode_uuid")
    private UUID barcodeUuid;
    @Column(name = "is_occupied", columnDefinition = "BOOLEAN DEFAULT 'FALSE'", nullable = false)
    private boolean isOccupied;
    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    public StorageLocations () {}

    public StorageLocations (UUID ownerUuid, String name)
    {
        this.ownerUuid = ownerUuid;
        this.name = name;
    }

    public UUID getUuid ()
    {
        return uuid;
    }
    public UUID getOwnerUuid ()
    {
        return ownerUuid;
    }

    public void setProductUuid (UUID productUuid)
    {
        this.productUuid = productUuid;
    }

    public UUID getProductUuid() {
        return productUuid;
    }

    public void setName(String name)
    {
        this.name = name;
    }
    public String getName ()
    {
        return name;
    }

    public void setParentUuid (UUID parentUuid)
    {
        this.parentUuid = parentUuid;
    }
    public UUID getParentUuid ()
    {
        return parentUuid;
    }

    public void setBarcodeUuid (UUID barcodeUuid)
    {
        this.barcodeUuid = barcodeUuid;
    }
    public UUID getBarcodeUuid ()
    {
        return barcodeUuid;
    }

    public void setOccupied (boolean isOccupied)
    {
        this.isOccupied = isOccupied;
    }
    public boolean isOccupied ()
    {
        return isOccupied;
    }

    public LocalDateTime getCreatedAt ()
    {
        return createdAt;
    }

}
