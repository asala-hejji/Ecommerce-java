package com.ecommerce.model;

import java.util.List;

/**
 * CONCEPTS : heritage, redefinition, SURCHARGE (meme nom, parametres differents).
 */
public final class Administrateur extends Utilisateur {

    public Administrateur(String nom, String prenom, String email, String motDePasse, String telephone) {
        super(nom, prenom, email, motDePasse, telephone);
    }

    @Override
    public String getRole() {
        return "ADMIN";
    }

    /** Surcharge n°1 : on donne un produit deja cree. */
    public void ajouterProduit(List<Produit> catalogue, Produit produit) {
        catalogue.add(produit);
    }

    /** Surcharge n°2 : on donne les informations, l'admin cree le produit. */
    public Produit ajouterProduit(List<Produit> catalogue, String nom, double prix, int stock, Categorie categorie) {
        Produit produit = new Produit(nom, "", prix, stock, categorie);
        catalogue.add(produit);
        return produit;
    }

    public void supprimerProduit(List<Produit> catalogue, Produit produit) {
        catalogue.remove(produit);
    }
}
