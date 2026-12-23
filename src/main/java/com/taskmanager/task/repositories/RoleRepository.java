package com.taskmanager.task.repositories;

import com.taskmanager.task.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.swing.text.html.Option;
import java.util.List;
import java.util.Optional;

@Repository
public interface RoleRepository extends JpaRepository<Role, Integer> {

    List<Role> findByFlagTrue();

    @Modifying
    @Query("UPDATE Role t SET t.flag = false WHERE t.id = :id")
    void updateRole(@Param("id") Integer id);

    boolean existsByRoleName(String roleName);

    Optional<Role> findByRoleIdAndFlagTrue(Integer roleId);

}
