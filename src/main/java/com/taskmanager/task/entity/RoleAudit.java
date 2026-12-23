package com.taskmanager.task.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(
        name = "role_audit",
        uniqueConstraints = @UniqueConstraint(
                name = "uk_role_audit_role_name",
                columnNames = "role_name"
        )
)
public class RoleAudit {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "role_id", nullable = false)
    private int roleId;

    @Column(name = "role_name", nullable = false)
    private String roleName;

    @Column(name = "event_type", nullable = false)
    private String eventType;

    @CreationTimestamp
    @Column(name = "occurred_at", nullable = false)
    private LocalDateTime occurredAt;

    protected RoleAudit() {
    }

    public RoleAudit(int roleId, String roleName, String eventType) {
        this.roleId = roleId;
        this.roleName = roleName;
        this.eventType = eventType;
    }
}
