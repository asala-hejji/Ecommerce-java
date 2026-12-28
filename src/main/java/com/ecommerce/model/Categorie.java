package com.ecommerce.model;

/**
 * (Plus tard, DEV 4 ajoutera ici les annotations JPA : @Entity, @Id, @GeneratedValue.)
 */
public class Categorie {

    private Long id;

    private String nom;
    private String description;

    /** Constructeur vide utilise plus tard par JPA (DEV 4). */
    protected Categorie() {
    }

    public Categorie(String nom, String description) {
        this.nom = nom;
        this.description = description;
    }

    public Long getId() { return id; }
    public String getNom() { return nom; }
    public String getDescription() { return description; }

    @Override
    public String toString() {
        return nom;
    }
}
