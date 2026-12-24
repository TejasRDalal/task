package com.taskmanager.task.service.impl;

import com.taskmanager.task.entity.RoleAudit;
import com.taskmanager.task.event.RoleCreatedEvent;
import com.taskmanager.task.exception.RoleException;
import com.taskmanager.task.entity.Role;
import com.taskmanager.task.repositories.RoleAuditRepository;
import com.taskmanager.task.repositories.RoleRepository;
import com.taskmanager.task.service.RoleService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import javax.management.relation.RoleNotFoundException;
import java.util.List;
import java.util.Optional;

@Service
public class RoleServiceImpl implements RoleService {

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private RoleAuditRepository roleAuditRepository;

    @Autowired
    private ApplicationEventPublisher eventPublisher;

    @CacheEvict(cacheNames = "roles", allEntries = true)
    @Override
    @Transactional
    public void addRole(Role role) {
        if (roleRepository.existsByRoleName(role.getRoleName())){
            throw new RoleException("A role with that name already exists");
        }
        Role savedRole = roleRepository.save(role);

        roleAuditRepository.save(new RoleAudit(
                savedRole.getRoleId(),
                savedRole.getRoleName(),
                "ROLE_CREATED"
        ));

        eventPublisher.publishEvent(new RoleCreatedEvent(
                savedRole.getRoleId(),
                savedRole.getRoleName()
        ));
    }

    @Override
    @Transactional
    @CacheEvict(cacheNames = "roles", allEntries = true)
    public void deleteRole(Integer roleId) {
        roleRepository.updateRole(roleId);

    }

    @Cacheable("roles")
    @CacheEvict(cacheNames = "roles", allEntries = true)
    @Override
    public List<Role> getAllRoles() {
       return roleRepository.findByFlagTrue();
    }

    @Override
    public Optional<Role> getRoleById(Integer roleId) {
        return roleRepository.findById(roleId);
    }

    @Override
    @Transactional
    @CacheEvict(cacheNames = "roles", allEntries = true)
    public void updateRole(Role request) {
        int roleId = request.getRoleId();

        Role existingRole = roleRepository.findById(roleId)
                .orElseThrow(() -> new RoleException("ID " + roleId));

        existingRole.setRoleName(request.getRoleName());
    }
}
