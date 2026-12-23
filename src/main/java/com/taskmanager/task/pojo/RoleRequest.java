package com.taskmanager.task.pojo;

import com.taskmanager.task.entity.Role;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;
public record RoleRequest(int id,
                          @NotNull(message = "Role name is required") String roleName,
                          boolean flag,
                          LocalDateTime createdAt,
                          LocalDateTime updatedAt) {
    public static RoleRequest from(Role role) {
        return new RoleRequest(
                role.getRoleId(),
                role.getRoleName(),
                role.isFlag(),
                role.getCreatedAt(),
                role.getUpdatedAt()
        );
    }
}
