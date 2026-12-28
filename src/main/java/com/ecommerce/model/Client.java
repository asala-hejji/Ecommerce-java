package com.ecommerce.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * CONCEPTS : heritage, redefinition (@Override).
 * final : obligatoire (ou sealed / non-sealed) pour heriter d'une classe sealed.
 */
public final class Client extends Utilisateur {

    private final LocalDate dateInscription = LocalDate.now();
    private final List<Adresse> adresses = new ArrayList<>();

    public Client(String nom, String prenom, String email, String motDePasse, String telephone) {
        super(nom, prenom, email, motDePasse, telephone);
    }

    @Override
    public String getRole() {
        return "CLIENT";
    }

    /** Redefinition : on reprend l'affichage du parent et on ajoute la date. */
    @Override
    public String afficher() {
        return super.afficher() + " - inscrit le " + dateInscription;
    }

    public void ajouterAdresse(Adresse adresse) {
        adresses.add(adresse);
    }

    public LocalDate getDateInscription() { return dateInscription; }
    public List<Adresse> getAdresses() { return adresses; }
}
