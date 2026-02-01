package com.jadi.mini_jira.entity;

import com.jadi.mini_jira.enums.ActivityType;
import com.jadi.mini_jira.enums.EntityType;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "activity_logs")
public class ActivityLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private ActivityType action;

    @Enumerated(EnumType.STRING)
    private EntityType entityType;

    private Long entityId;

    private String performedBy;

    private String description;

    private LocalDateTime createdAt;

    @Column(name = "ip_address")
    private String ipAddress;

    public ActivityLog() {

    }

    @PrePersist
    public void onCreate() {
        this.createdAt = LocalDateTime.now();
    }

    public ActivityLog(ActivityType action,
                       EntityType entityType,
                       String performedBy, String description,
                       LocalDateTime createdAt) {
        this.action = action;
        this.entityType = entityType;
        this.performedBy = performedBy;
        this.description = description;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public ActivityType getAction() {
        return action;
    }

    public void setAction(ActivityType action) {
        this.action = action;
    }

    public EntityType getEntityType() {
        return entityType;
    }

    public void setEntityType(EntityType entityType) {
        this.entityType = entityType;
    }

    public Long getEntityId() {
        return entityId;
    }

    public void setEntityId(Long entityId) {
        this.entityId = entityId;
    }

    public String getPerformedBy() {
        return performedBy;
    }

    public void setPerformedBy(String performedBy) {
        this.performedBy = performedBy;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public String getIpAddress() {
        return ipAddress;
    }

    public void setIpAddress(String ipAddress) {
        this.ipAddress = ipAddress;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }


}
