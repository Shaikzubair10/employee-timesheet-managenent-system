package com.zubair.employeetimesheet.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.zubair.employeetimesheet.entity.Role;
import com.zubair.employeetimesheet.repository.RoleRepository;

@Service
public class RoleService {

    @Autowired
    private RoleRepository roleRepository;

    public Role saveRole(Role role) {
        return roleRepository.save(role);
    }

    public List<Role> getAllRoles() {
        return roleRepository.findAll();
    }
    public Role getRoleById(Long id) {
        return roleRepository.findById(id).orElse(null);
    }

    public Role updateRole(Long id, Role role) {

        Role existingRole =
                roleRepository.findById(id).orElse(null);

        if (existingRole != null) {

            existingRole.setRoleName(role.getRoleName());

            return roleRepository.save(existingRole);
        }

        return null;
    }

    public void deleteRole(Long id) {
        roleRepository.deleteById(id);
    }
}