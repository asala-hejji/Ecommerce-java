package com.ecommerce.model;

/**
 * CONCEPT : INTERFACE.
 * Utilisateur et Produit l'implementent : ils doivent ecrire afficher().
 */
public interface Affichable {

    String afficher();

    /** Methode default : deja ecrite, toutes les classes en profitent. */
    default void imprimer() {
        System.out.println(afficher());
    }
}
