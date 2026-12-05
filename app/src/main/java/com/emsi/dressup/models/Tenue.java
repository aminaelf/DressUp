/*
 * Projet : DressUp
 * Fichier : Tenue.java
 * Description : Classe modèle représentant une tenue (haut + bas + chaussures)
 * Responsable(s) :
 * - EL OUARDI Salma
 */
package com.emsi.dressup.models;

public class Tenue {

    private String nom;
    private Vetement haut;
    private Vetement bas;
    private Vetement chaussures;
    private String date;   // ex : "12/12/2026"
    private String heure;  // ex : "09:30"

    public Tenue(String nom, Vetement haut, Vetement bas, Vetement chaussures,
                 String date, String heure) {
        this.nom = nom;
        this.haut = haut;
        this.bas = bas;
        this.chaussures = chaussures;
        this.date = date;
        this.heure = heure;
    }

    public String getNom() { return nom; }
    public Vetement getHaut() { return haut; }
    public Vetement getBas() { return bas; }
    public Vetement getChaussures() { return chaussures; }
    public String getDate() { return date; }
    public String getHeure() { return heure; }

    // Texte affiché dans la ListView des tenues
    @Override
    public String toString() {
        return nom + "\nPrévue le " + date + " à " + heure;
    }
}
