package com.taskmanager.task.repositories;

import com.taskmanager.task.entity.RoleAudit;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleAuditRepository extends JpaRepository<RoleAudit, Long> {
}
