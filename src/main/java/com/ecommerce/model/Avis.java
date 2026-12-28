package com.ecommerce.model;

import java.time.LocalDate;

/**
 * CONCEPT : RECORD (deuxieme exemple).
 */
public record Avis(String nomClient, String nomProduit, int note, String commentaire, LocalDate date) {

    public Avis {
        if (note < 1 || note > 5) {
            throw new IllegalArgumentException("La note doit etre entre 1 et 5");
        }
    }

    /** Constructeur supplementaire : la date du jour est mise automatiquement. */
    public Avis(String nomClient, String nomProduit, int note, String commentaire) {
        this(nomClient, nomProduit, note, commentaire, LocalDate.now());
    }
}
