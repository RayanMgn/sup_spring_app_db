package com.example.Spring_App.model;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class Produits {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "id", nullable = false)
    private Long id;

    private String nom;
    private String description;
    private Double prix;
    @OneToMany
    private List<Categorie> categorie;
    private Integer stockQuantite;
    private String lienImage;


}
