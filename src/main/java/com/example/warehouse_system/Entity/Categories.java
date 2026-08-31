package com.example.warehouse_system.Entity;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
public class Categories {
    @Id
    @GeneratedValue (strategy = GenerationType.UUID)
    @Column(name = "uuid")
    private UUID id;
    @Column(name = "owner_uuid", nullable = false)
    private UUID ownerUuid;
    @Column (name = "name", nullable = false)
    private String name;
    @Column (name = "discription")
    private String description;
    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    public Categories () { }

    public Categories (String name, UUID ownerUuid)
    {
        this.name = name;
        this.ownerUuid = ownerUuid;
    }
    public void setName (String name)
    {
        this.name = name;
    }
    public String getName() {
        return name;
    }

    public UUID getOwnerUuid() {
        return ownerUuid;
    }

    public void setDescription(String description) {
        this.description = description;
    }
    public String getDescription() {
        return description;
    }

    public LocalDateTime getCreatedAt()
    {
        return createdAt;
    }

}
