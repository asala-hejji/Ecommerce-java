package com.ecommerce.model;

/**
 * CONCEPTS : classe, encapsulation, SURCHARGE de appliquerRemise(...).
 * (Plus tard, DEV 4 ajoutera ici les annotations JPA : @Entity, @Id, @GeneratedValue, @ManyToOne.)
 */
public class Produit implements Affichable {

    private Long id;

    private String nom;
    private String description;
    private double prix;
    private int stock;
    private boolean actif = true;

    private Categorie categorie;

    /** Constructeur vide utilise plus tard par JPA (DEV 4). */
    protected Produit() {
    }

    public Produit(String nom, String description, double prix, int stock, Categorie categorie) {
        if (prix < 0 || stock < 0) {
            throw new IllegalArgumentException("Prix et stock doivent etre positifs");
        }
        this.nom = nom;
        this.description = description;
        this.prix = prix;
        this.stock = stock;
        this.categorie = categorie;
    }

    public boolean verifierStock(int quantite) {
        return stock >= quantite;
    }

    public void diminuerStock(int quantite) {
        if (!verifierStock(quantite)) {
            throw new IllegalArgumentException("Stock insuffisant pour " + nom);
        }
        stock = stock - quantite;
    }

    public void augmenterStock(int quantite) {
        stock = stock + quantite;
    }

    /** Surcharge n°1 : remise en pourcentage. */
    public void appliquerRemise(double pourcentage) {
        prix = prix - prix * pourcentage / 100;
    }

    /** Surcharge n°2 : remise donnee par une lambda (interface fonctionnelle Remise). */
    public void appliquerRemise(Remise remise) {
        prix = remise.appliquer(prix);
    }

    @Override
    public String afficher() {
        return nom + " - " + prix + " DH (stock : " + stock + ")";
    }

    @Override
    public String toString() {
        return afficher();
    }

    // ---------- Getters / setters ----------

    public Long getId() { return id; }
    public String getNom() { return nom; }
    public String getDescription() { return description; }
    public double getPrix() { return prix; }
    public int getStock() { return stock; }
    public boolean isActif() { return actif; }
    public void setActif(boolean actif) { this.actif = actif; }
    public Categorie getCategorie() { return categorie; }
}
