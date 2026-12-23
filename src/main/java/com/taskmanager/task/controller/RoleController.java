package com.taskmanager.task.controller;

import com.taskmanager.task.exception.RoleException;
import com.taskmanager.task.pojo.MessageResponse;
import com.taskmanager.task.entity.Role;
import com.taskmanager.task.pojo.RoleRequest;
import com.taskmanager.task.pojo.RoleResponse;
import com.taskmanager.task.service.RoleService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/roles")
public class RoleController {

    @Autowired
    private RoleService roleService;

    @Autowired
    @Qualifier("virtualThreadExecutor")
    private Executor virtualThreadExecutor;

    @PostMapping("/add")
    public CompletableFuture<ResponseEntity<MessageResponse>> addRole(@Valid @RequestBody RoleRequest roleRequest) {

        Role role = new Role();
        role.setRoleName(roleRequest.roleName());

        return CompletableFuture.runAsync(
                () -> roleService.addRole(role), virtualThreadExecutor)
                .thenApply(ignored -> ResponseEntity.status(HttpStatus.CREATED)
                        .body( new MessageResponse("Role created successfully")));
    }

    @PutMapping("/update")
    public CompletableFuture<ResponseEntity<MessageResponse>> updateRole(@Valid @RequestBody RoleRequest roleRequest) {

        Role role = new Role();
        role.setRoleName(roleRequest.roleName());
        role.setRoleId(roleRequest.id());

        return CompletableFuture.runAsync(() ->
                roleService.addRole(role), virtualThreadExecutor)
                .thenApply(ignored -> ResponseEntity.ok(new MessageResponse("Role updated successfully")));
    }

    @GetMapping("/getAll")
    public CompletableFuture<ResponseEntity<List<Role>>> getRoles() {
        return CompletableFuture.supplyAsync(() ->
                new ResponseEntity<List<Role>>(roleService.getAllRoles(), HttpStatus.OK), virtualThreadExecutor);
    }

    @DeleteMapping("/delete/{roleId}")
    public CompletableFuture<ResponseEntity<MessageResponse>> deleteRole(@PathVariable Integer roleId) {
        return CompletableFuture.runAsync(() -> roleService.deleteRole(roleId), virtualThreadExecutor)
                .thenApply(ignored -> ResponseEntity.ok(new MessageResponse("Role deleted successfully")));
    }

    @GetMapping("/get/{roleId}")
    public Role getRole(@PathVariable Integer roleId) {
        return roleService.getRoleById(roleId).isPresent() ? roleService.getRoleById(roleId).get() : null;
    }

    @GetMapping("/get/by-name/{roleName}")
    public CompletableFuture<ResponseEntity<List<Role>>> findRole(@PathVariable String roleName) {

        String roleNameLower = roleName.toLowerCase();
        return CompletableFuture.supplyAsync(
                () -> Optional.of(roleService.getAllRoles()
                            .stream()
                            .filter(role -> role.getRoleName().toLowerCase(Locale.ROOT)
                                    .contains(roleNameLower))
                            .toList())
                            .filter(roles -> !roles.isEmpty())
                            .map(ResponseEntity::ok)
                            .orElseThrow(() -> new RoleException("Role not found with name: " + roleName)), virtualThreadExecutor);
    }

}
