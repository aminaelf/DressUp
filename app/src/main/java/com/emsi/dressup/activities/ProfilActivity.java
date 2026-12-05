/*
 * Projet : DressUp
 * Fichier : ProfilActivity.java
 * Description : Interface du profil de l'utilisateur et déconnexion
 * Responsable(s) :
 * - EL FARISSI Amina
 */
package com.emsi.dressup.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.emsi.dressup.R;
import com.emsi.dressup.data.DataRepository;

public class ProfilActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profil);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        // 1. Récupérer les données envoyées par l'accueil (putExtra)
        String nom = getIntent().getStringExtra("nom");
        String email = getIntent().getStringExtra("email");

        // 2. Afficher les informations
        TextView tvNomProfil = findViewById(R.id.tvNomProfil);
        TextView tvValeurNom = findViewById(R.id.tvValeurNom);
        TextView tvValeurEmail = findViewById(R.id.tvValeurEmail);
        TextView tvValeurVetements = findViewById(R.id.tvValeurVetements);
        TextView tvValeurTenues = findViewById(R.id.tvValeurTenues);

        tvNomProfil.setText(getString(R.string.bonjour_nom, nom));
        tvValeurNom.setText(nom);
        tvValeurEmail.setText(email);
        tvValeurVetements.setText(String.valueOf(DataRepository.vetements.size()));
        tvValeurTenues.setText(String.valueOf(DataRepository.tenues.size()));

        // 3. Bouton de déconnexion (avec confirmation)
        Button btnDeconnexion = findViewById(R.id.btnDeconnexion);
        btnDeconnexion.setOnClickListener(v -> confirmerDeconnexion());
    }

    // Affiche une boîte de dialogue (AlertDialog) pour confirmer la déconnexion
    private void confirmerDeconnexion() {
        new AlertDialog.Builder(this)
                .setTitle(R.string.dialog_deconnexion_titre)
                .setMessage(R.string.dialog_deconnexion_message)
                .setPositiveButton(R.string.oui, (dialog, which) -> {
                    // Retour à la connexion en fermant tous les autres écrans
                    Intent intent = new Intent(ProfilActivity.this, LoginActivity.class);
                    intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    startActivity(intent);
                })
                .setNegativeButton(R.string.non, null)
                .show();
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
