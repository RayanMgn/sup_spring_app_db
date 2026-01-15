package com.example.Spring_App.model;

import jakarta.persistence.*;
import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Entity
public class Commande {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;


    @ManyToOne
    private Users user;
    private String orderDate;
    private Double totalAmount;
    @ManyToOne
    private Status status;
    @ManyToOne
    private Produits produit;
    private Integer quantite;
    private LocalDateTime dateCommande = LocalDateTime.now();

}
