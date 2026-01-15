package com.example.Spring_App.repository;

import com.example.Spring_App.model.Role;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepository extends JpaRepository<Role, Long> {
}
