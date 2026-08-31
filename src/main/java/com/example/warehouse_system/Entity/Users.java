package com.example.warehouse_system.Entity;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
public class Users {
    @Id
    @GeneratedValue (strategy = GenerationType.UUID)
    @Column(name = "uuid")
    private UUID id;
    @Column(nullable = false, name = "username")
    private String userName;
    @Column(nullable = false, name = "email")
    private String email;
    @Column(nullable = false)
    private String passwordHash;
    @Column(nullable = false, columnDefinition = "VARCHAR(50) DEFAULT 'USER'")
    private String role;
    @Column(columnDefinition = "true")
    private boolean isActiveted;
    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
    private LocalDateTime deletedAt;

    public Users () { }

    public Users(String userName, String email, String passwordHash, LocalDateTime createdAt) {
        this.userName = userName;
        this.email = email;
        this.passwordHash = passwordHash;
        this.createdAt = createdAt;
    }
    public UUID getId ()
    {
        return id;
    }

    public void setUserName (String userName)
    {
        this.userName = userName;
    }
    public String getUserName ()
    {
        return userName;
    }

    public void setEmail (String email)
    {
        this.email = email;
    }
    public String getEmail ()
    {
        return email;
    }

    public void setPasswordHash (String passwordHash)
    {
        this.passwordHash = passwordHash;
    }
    public String getPasswordHash ()
    {
        return passwordHash;
    }

    public void setRole (String role)
    {
        this.role = role;
    }
    public String getRole ()
    {
        return role;
    }

    public void setActive (boolean isActiveted)
    {
        this.isActiveted = isActiveted;
    }
    public boolean isActive()
    {
        return isActiveted;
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
