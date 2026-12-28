package com.ecommerce.model;

/**
 * CONCEPT : INTERFACE FONCTIONNELLE (une seule methode abstraite).
 * On peut donc l'ecrire avec une lambda :
 *     Remise moinsDix = prix -> prix - 10;
 */
@FunctionalInterface
public interface Remise {

    double appliquer(double prix);
}
