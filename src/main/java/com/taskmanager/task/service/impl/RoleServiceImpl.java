package com.taskmanager.task.service.impl;

import com.taskmanager.task.exception.RoleException;
import com.taskmanager.task.pojo.Role;
import com.taskmanager.task.repositories.RoleRepository;
import com.taskmanager.task.service.RoleService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RoleServiceImpl implements RoleService {

    @Autowired
    private RoleRepository roleRepository;

    @CacheEvict(cacheNames = "roles", allEntries = true)
    @Override
    public void addRole(Role role) {
        if (roleRepository.existsByRoleName(role.getRoleName())){
            throw new RoleException("A role with that name already exists");
        }
    roleRepository.save(role);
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
    public void updateRole(Role role) {
        roleRepository.save(role);
    }
}
