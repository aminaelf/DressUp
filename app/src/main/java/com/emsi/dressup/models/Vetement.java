/*
 * Projet : DressUp
 * Fichier : Vetement.java
 * Description : Classe modèle représentant un vêtement de la garde-robe
 * Responsable(s) :
 * - EL MACHHABI Wissal
 */
package com.emsi.dressup.models;

public class Vetement {

    private int id;
    private String nom;
    private String marque;
    private String categorie;   // Haut, Bas, Chaussures ou Accessoire
    private String couleur;
    private String saison;      // Été, Hiver ou Toutes saisons
    private String occasions;   // ex : "Travail, Soirée"
    private int image;          // identifiant de l'image (R.drawable.xxx)

    public Vetement(int id, String nom, String marque, String categorie,
                    String couleur, String saison, String occasions, int image) {
        this.id = id;
        this.nom = nom;
        this.marque = marque;
        this.categorie = categorie;
        this.couleur = couleur;
        this.saison = saison;
        this.occasions = occasions;
        this.image = image;
    }

    // ----- Getters -----
    public int getId() { return id; }
    public String getNom() { return nom; }
    public String getMarque() { return marque; }
    public String getCategorie() { return categorie; }
    public String getCouleur() { return couleur; }
    public String getSaison() { return saison; }
    public String getOccasions() { return occasions; }
    public int getImage() { return image; }

    // ----- Setters (utilisés lors de la modification) -----
    public void setNom(String nom) { this.nom = nom; }
    public void setMarque(String marque) { this.marque = marque; }
    public void setCategorie(String categorie) { this.categorie = categorie; }
    public void setCouleur(String couleur) { this.couleur = couleur; }
    public void setSaison(String saison) { this.saison = saison; }
    public void setOccasions(String occasions) { this.occasions = occasions; }
    public void setImage(int image) { this.image = image; }

    // Texte affiché par défaut (ex : dans les Spinner de création de tenue)
    @Override
    public String toString() {
        return nom + " (" + couleur + ")";
    }
}
