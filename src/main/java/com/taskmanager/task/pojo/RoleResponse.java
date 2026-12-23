package com.taskmanager.task.pojo;

import com.taskmanager.task.entity.Role;

import java.time.LocalDateTime;

public record RoleResponse(int id,
                           String roleName,
                           boolean flag,
                           LocalDateTime createdAt,
                           LocalDateTime updatedAt) {
    public static RoleResponse from(Role role) {
        return new RoleResponse(
                role.getRoleId(),
                role.getRoleName(),
                role.isFlag(),
                role.getCreatedAt(),
                role.getUpdatedAt()
        );
    }
}
