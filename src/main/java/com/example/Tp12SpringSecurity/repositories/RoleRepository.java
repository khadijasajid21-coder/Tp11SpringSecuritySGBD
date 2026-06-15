package com.example.Tp12SpringSecurity.repositories;

import com.example.Tp12SpringSecurity.entities.Role;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Role findByName(String name);
}