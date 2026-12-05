/*
 * Projet : DressUp
 * Fichier : DataRepository.java
 * Description : Données fictives de l'application (vêtements, tenues, utilisateur)
 *               stockées dans des listes en mémoire et partagées par toutes les activités.
 *               Au TP2, cette classe sera remplacée par la base de données.
 * Responsable(s) :
 * - EL MACHHABI Wissal
 */
package com.emsi.dressup.data;

import com.emsi.dressup.R;
import com.emsi.dressup.models.Tenue;
import com.emsi.dressup.models.Vetement;

import java.util.ArrayList;

public class DataRepository {

    // ----- Utilisateur connecté -----
    public static String nomUtilisateur = "Amina";
    public static String emailUtilisateur = "amina@emsi.ma";

    // ----- Listes de données (static = une seule liste pour toute l'application) -----
    public static ArrayList<Vetement> vetements = new ArrayList<>();
    public static ArrayList<Tenue> tenues = new ArrayList<>();

    private static int prochainId = 1;

    // Ce bloc s'exécute une seule fois : il remplit les listes avec des données fictives
    static {
        ajouterVetement("T-shirt blanc", "Zara", "Haut", "Blanc", "Été", "Décontracté");
        ajouterVetement("Chemise en lin", "Mango", "Haut", "Beige", "Été", "Travail");
        ajouterVetement("Pull en laine", "H&M", "Haut", "Bordeaux", "Hiver", "Décontracté");
        ajouterVetement("Blouse en soie", "Massimo Dutti", "Haut", "Rose", "Toutes saisons", "Soirée, Travail");
        ajouterVetement("Jean droit", "Levi's", "Bas", "Bleu", "Toutes saisons", "Décontracté");
        ajouterVetement("Pantalon tailleur", "Zara", "Bas", "Noir", "Toutes saisons", "Travail");
        ajouterVetement("Jupe plissée", "Bershka", "Bas", "Vert", "Été", "Soirée");
        ajouterVetement("Jogging", "Nike", "Bas", "Gris", "Toutes saisons", "Sport");
        ajouterVetement("Baskets blanches", "Adidas", "Chaussures", "Blanc", "Toutes saisons", "Décontracté, Sport");
        ajouterVetement("Escarpins", "Aldo", "Chaussures", "Noir", "Toutes saisons", "Soirée, Travail");
        ajouterVetement("Bottines", "Clarks", "Chaussures", "Marron", "Hiver", "Décontracté");
        ajouterVetement("Sac à main", "Guess", "Accessoire", "Noir", "Toutes saisons", "Travail, Soirée");
        ajouterVetement("Écharpe", "Mango", "Accessoire", "Beige", "Hiver", "Décontracté");

        tenues.add(new Tenue("Tenue de bureau", getVetementParId(2), getVetementParId(6),
                getVetementParId(10), "08/12/2026", "08:30"));
        tenues.add(new Tenue("Sortie entre amies", getVetementParId(1), getVetementParId(5),
                getVetementParId(9), "13/12/2026", "16:00"));
    }

    // Ajoute un vêtement avec un nouvel identifiant et l'image qui correspond à sa catégorie
    public static Vetement ajouterVetement(String nom, String marque, String categorie,
                                           String couleur, String saison, String occasions) {
        Vetement v = new Vetement(prochainId, nom, marque, categorie, couleur, saison,
                occasions, imagePourCategorie(categorie));
        prochainId++;
        vetements.add(v);
        return v;
    }

    // Cherche un vêtement grâce à son identifiant (renvoie null s'il n'existe pas)
    public static Vetement getVetementParId(int id) {
        for (Vetement v : vetements) {
            if (v.getId() == id) {
                return v;
            }
        }
        return null;
    }

    // Renvoie les vêtements d'une catégorie ("Toutes" = tous les vêtements)
    public static ArrayList<Vetement> getVetementsParCategorie(String categorie) {
        ArrayList<Vetement> resultat = new ArrayList<>();
        for (Vetement v : vetements) {
            if (categorie.equals("Toutes") || v.getCategorie().equals(categorie)) {
                resultat.add(v);
            }
        }
        return resultat;
    }

    // Supprime un vêtement de la garde-robe
    public static void supprimerVetement(Vetement v) {
        vetements.remove(v);
    }

    // Choisit l'image à afficher selon la catégorie
    public static int imagePourCategorie(String categorie) {
        switch (categorie) {
            case "Bas":
                return R.drawable.ic_bas;
            case "Chaussures":
                return R.drawable.ic_chaussures;
            case "Accessoire":
                return R.drawable.ic_accessoire;
            default:
                return R.drawable.ic_haut;
        }
    }
}
