package com.example.Spring_App.dto;

import com.example.Spring_App.model.Users;
import lombok.Value;

import java.io.Serializable;

/**
 * DTO for {@link com.example.Spring_App.model.Users}
 */
@Value
public class UsersDto implements Serializable {
    Long id;
    String email;
    String nom;
    String prenom;

    public UsersDto(Users users) {
        this.id = users.getId();
        this.email = users.getEmail();
        this.nom = users.getNom();
        this.prenom = users.getPrenom();
    }
}