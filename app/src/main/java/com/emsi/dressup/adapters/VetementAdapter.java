/*
 * Projet : DressUp
 * Fichier : VetementAdapter.java
 * Description : Adaptateur (ArrayAdapter) qui affiche chaque vêtement dans la ListView
 *               avec son image, son nom et sa catégorie (layout item_vetement.xml)
 * Responsable(s) :
 * - EL MACHHABI Wissal
 */
package com.emsi.dressup.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.emsi.dressup.R;
import com.emsi.dressup.models.Vetement;

import java.util.ArrayList;

public class VetementAdapter extends ArrayAdapter<Vetement> {

    public VetementAdapter(Context context, ArrayList<Vetement> vetements) {
        super(context, 0, vetements);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        // 1. Créer la vue de la ligne si elle n'existe pas encore
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext())
                    .inflate(R.layout.item_vetement, parent, false);
        }

        // 2. Récupérer le vêtement à afficher à cette position
        Vetement vetement = getItem(position);

        // 3. Remplir les composants de la ligne
        ImageView imgVetement = convertView.findViewById(R.id.imgVetement);
        TextView tvNom = convertView.findViewById(R.id.tvNomVetement);
        TextView tvInfos = convertView.findViewById(R.id.tvInfosVetement);

        imgVetement.setImageResource(vetement.getImage());
        tvNom.setText(vetement.getNom());
        tvInfos.setText(vetement.getCategorie() + " • " + vetement.getCouleur()
                + " • " + vetement.getMarque());

        return convertView;
    }
}
