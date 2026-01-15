package com.example.Spring_App.model;

import jakarta.persistence.*;
import lombok.Data;
import org.springframework.security.core.GrantedAuthority;

@Data
@Entity
public class Role implements GrantedAuthority {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * nom de lu role
     */
    private String name;

    /**
     * Returns the authority of this Role.
     * @return the authority of this Role
     */
    @Override
    public String getAuthority() {
        return this.name;
    }
}