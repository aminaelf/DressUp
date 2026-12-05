/*
 * Projet : DressUp
 * Fichier : AccueilActivity.java
 * Description : Interface d'accueil (tableau de bord) avec le menu d'options
 * Responsable(s) :
 * - EL OUARDI Salma
 */
package com.emsi.dressup.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.emsi.dressup.R;
import com.emsi.dressup.data.DataRepository;

public class AccueilActivity extends AppCompatActivity {

    private TextView tvNbVetements, tvNbTenues;
    private String nom;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_accueil);

        // 1. Récupérer le nom envoyé par l'écran de connexion
        nom = getIntent().getStringExtra("nom");
        if (nom == null) {
            nom = DataRepository.nomUtilisateur;
        }

        TextView tvBienvenue = findViewById(R.id.tvBienvenue);
        tvBienvenue.setText(getString(R.string.bonjour_nom, nom));

        tvNbVetements = findViewById(R.id.tvNbVetements);
        tvNbTenues = findViewById(R.id.tvNbTenues);

        // 2. Boutons de navigation vers les autres écrans
        Button btnGardeRobe = findViewById(R.id.btnGardeRobe);
        Button btnCreerTenue = findViewById(R.id.btnCreerTenue);
        Button btnMesTenues = findViewById(R.id.btnMesTenues);

        btnGardeRobe.setOnClickListener(v ->
                startActivity(new Intent(AccueilActivity.this, GardeRobeActivity.class)));

        btnCreerTenue.setOnClickListener(v ->
                startActivity(new Intent(AccueilActivity.this, CreationTenueActivity.class)));

        btnMesTenues.setOnClickListener(v ->
                startActivity(new Intent(AccueilActivity.this, TenuesActivity.class)));
    }

    // onResume est appelée à chaque retour sur l'accueil : on actualise les compteurs
    @Override
    protected void onResume() {
        super.onResume();
        tvNbVetements.setText(String.valueOf(DataRepository.vetements.size()));
        tvNbTenues.setText(String.valueOf(DataRepository.tenues.size()));
    }

    // ----- Menu d'options (les 3 points en haut à droite) -----

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_accueil, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.action_profil) {
            // Ouvrir le profil en transmettant le nom et l'e-mail
            Intent intent = new Intent(this, ProfilActivity.class);
            intent.putExtra("nom", nom);
            intent.putExtra("email", DataRepository.emailUtilisateur);
            startActivity(intent);
            return true;
        } else if (id == R.id.action_a_propos) {
            new AlertDialog.Builder(this)
                    .setTitle(R.string.dialog_a_propos_titre)
                    .setMessage(R.string.dialog_a_propos_message)
                    .setPositiveButton(R.string.ok, null)
                    .show();
            return true;
        } else if (id == R.id.action_deconnexion) {
            new AlertDialog.Builder(this)
                    .setTitle(R.string.dialog_deconnexion_titre)
                    .setMessage(R.string.dialog_deconnexion_message)
                    .setPositiveButton(R.string.oui, (dialog, which) -> {
                        startActivity(new Intent(this, LoginActivity.class));
                        finish();
                    })
                    .setNegativeButton(R.string.non, null)
                    .show();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
