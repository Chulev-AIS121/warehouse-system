package com.example.warehouse_system.Entity;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
public class AuditLogs {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "uuid", updatable = false)
    private UUID uuid;

    @Column(name = "owner_uuid", nullable = false)
    private UUID ownerUuid;

    @Column(name = "user_uuid", nullable = false)
    private UUID userUuid;

    @Column(name = "action", nullable = false)
    private String action;

    @Column(columnDefinition = "jsonb", nullable = false)
    private String details;   // храним JSON как строку

    @Column(name = "ip_address")
    private String ipAddress; // храним IP как строку

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    public AuditLogs () {}
    public AuditLogs (UUID ownerUuid, UUID userUuid, String action, String details, String ipAddress)
    {
        this.ownerUuid = ownerUuid;
        this.userUuid = userUuid;
        this.action =action;
        this.details = details;
        this.ipAddress = ipAddress;
    }

    public UUID getUuid()
    {
        return uuid;
    }

    public UUID getOwnerUuid() {
        return ownerUuid;
    }

    public UUID getUserUuid() {
        return userUuid;
    }

    public String getAction() {
        return action;
    }

    public String getDetails() {
        return details;
    }

    public String getIpAddress() {
        return ipAddress;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}