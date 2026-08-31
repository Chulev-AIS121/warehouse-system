package com.example.warehouse_system.Entity;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
public class WarehouseUsers {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "uuid", nullable = false)
    private UUID uuid;
    @Column(name = "warehouse_uuid", nullable = false)
    private UUID warehouseUuid;
    @Column(name = "user_uuid")
    private UUID userUuid;
    @Column(name = "role")
    private String role;
    @CreationTimestamp
    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    public WarehouseUsers () {}
    public WarehouseUsers (UUID warehouseUuid, UUID userUuid, String role)
    {
        this.warehouseUuid = warehouseUuid;
        this.userUuid = userUuid;
        this.role = role;
    }

    public UUID getUuid() {
        return uuid;
    }

    public UUID getWarehouseUuid() {
        return warehouseUuid;
    }

    public UUID getUserUuid() {
        return userUuid;
    }

    public String getRole() {
        return role;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

}
