package com.ecommerce.model;

import java.io.Serializable;

/**
 * CONCEPT : RECORD.
 * Java genere tout seul : le constructeur, les getters rue(), ville()...,
 * equals(), hashCode() et toString(). Les champs ne peuvent plus changer.
 */
public record Adresse(String rue, String ville, String codePostal, String pays) implements Serializable {

    /** Constructeur compact : sert a verifier les valeurs. */
    public Adresse {
        if (ville == null || ville.isBlank()) {
            throw new IllegalArgumentException("La ville est obligatoire");
        }
    }

    public String afficherAdresse() {
        return rue + ", " + codePostal + " " + ville + ", " + pays;
    }
}
