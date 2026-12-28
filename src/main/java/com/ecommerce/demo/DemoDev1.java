package com.ecommerce.demo;

import com.ecommerce.model.Administrateur;
import com.ecommerce.model.Adresse;
import com.ecommerce.model.Avis;
import com.ecommerce.model.Categorie;
import com.ecommerce.model.Client;
import com.ecommerce.model.Produit;
import com.ecommerce.model.Remise;
import com.ecommerce.model.Utilisateur;

import java.util.ArrayList;
import java.util.List;

/**
 * DEV 1 : demonstration de "POO & Structure de base" et "Heritage & Polymorphisme".
 */
public class DemoDev1 {

    public static void main(String[] args) {

        System.out.println("=== 1. Classes, objets, encapsulation ===");
        Client client = new Client("Benali", "Youssef", "youssef@mail.ma", "1234", "0611223344");
        Administrateur admin = new Administrateur("Alaoui", "Sara", "sara@shop.ma", "admin", "0600000000");
        client.imprimer();
        try {
            client.setEmail("mauvais-email");
        } catch (IllegalArgumentException e) {
            System.out.println("Refuse par le setter : " + e.getMessage());
        }

        System.out.println("\n=== 2. Records ===");
        Adresse adresse = new Adresse("12 rue Ibn Sina", "Rabat", "10000", "Maroc");
        client.ajouterAdresse(adresse);
        System.out.println(adresse);                       // toString genere
        System.out.println("Ville : " + adresse.ville());  // getter genere
        Avis avis = new Avis("Youssef", "Clavier", 5, "Tres bien");
        System.out.println(avis);

        System.out.println("\n=== 3. Sealed + classe abstraite ===");
        System.out.println("Utilisateur est sealed : " + Utilisateur.class.isSealed());
        System.out.println("Role du client : " + client.getRole());
        System.out.println("Role de l'admin : " + admin.getRole());

        System.out.println("\n=== 4. Interface fonctionnelle + lambda ===");
        Categorie info = new Categorie("Informatique", "PC et accessoires");
        Produit clavier = new Produit("Clavier", "Mecanique", 400, 10, info);
        Remise moinsCinquante = prix -> prix - 50;        // lambda
        clavier.appliquerRemise(moinsCinquante);
        System.out.println("Apres remise lambda : " + clavier.afficher());

        System.out.println("\n=== 5. Redefinition vs surcharge ===");
        System.out.println("Redefinition (afficher du Client) : " + client.afficher());
        clavier.appliquerRemise(10.0);                     // surcharge avec un double
        System.out.println("Surcharge appliquerRemise(double) : " + clavier.afficher());
        List<Produit> catalogue = new ArrayList<>();
        admin.ajouterProduit(catalogue, clavier);                              // surcharge n°1
        admin.ajouterProduit(catalogue, "Souris", 150, 20, info);              // surcharge n°2
        System.out.println("Catalogue : " + catalogue);

        System.out.println("\n=== 6. Up-casting ===");
        Utilisateur u1 = client;   // un Client EST un Utilisateur : conversion automatique
        Utilisateur u2 = admin;
        List<Utilisateur> utilisateurs = List.of(u1, u2);
        for (Utilisateur u : utilisateurs) {
            u.imprimer();          // polymorphisme : la bonne version de afficher() est appelee
        }

        System.out.println("\n=== 7. Down-casting + pattern matching ===");
        // Ancienne ecriture : test puis cast manuel
        if (u1 instanceof Client) {
            Client c = (Client) u1;
            System.out.println("Cast classique : " + c.getAdresses().size() + " adresse(s)");
        }
        // Pattern matching avec instanceof : test + cast en une seule fois
        if (u1 instanceof Client c) {
            System.out.println("Pattern matching : inscrit le " + c.getDateInscription());
        }
        // Pattern matching avec switch : pas besoin de default grace a sealed
        for (Utilisateur u : utilisateurs) {
            System.out.println(decrire(u));
        }
    }

    static String decrire(Utilisateur u) {
        return switch (u) {
            case Client c -> "Client " + c.getPrenom() + " avec " + c.getAdresses().size() + " adresse(s)";
            case Administrateur a -> "Administrateur " + a.getPrenom();
        };
    }
}
