package com.example.warehouse_system.Entity;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
public class Reports {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "uuid", nullable = false)
    private UUID uuid;
    @Column(name = "owner_uuid", nullable = false)
    private UUID ownerUuid;
    @Column(name = "name", nullable = false)
    private String name;
    @Column(name = "sql_query")
    private String sqlQuery;
    @CreationTimestamp
    @Column(name = "ctrated_at", nullable = false)
    private LocalDateTime createdAt;

    public Reports () {}
    public Reports (UUID ownerUuid, String name, String sqlQuery)
    {
        this.ownerUuid = ownerUuid;
        this.name = name;
        this.sqlQuery = sqlQuery;
    }

    public UUID getUuid() {
        return uuid;
    }

    public UUID getOwnerUuid() {
        return ownerUuid;
    }

    public String getName() {
        return name;
    }

    public String getSqlQuery() {
        return sqlQuery;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
