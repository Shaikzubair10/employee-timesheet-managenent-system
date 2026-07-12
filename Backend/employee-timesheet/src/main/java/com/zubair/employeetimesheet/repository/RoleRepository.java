package com.zubair.employeetimesheet.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.zubair.employeetimesheet.entity.Role;

public interface RoleRepository
        extends JpaRepository<Role, Long> {

    Optional<Role> findByRoleName(
            String roleName);

}