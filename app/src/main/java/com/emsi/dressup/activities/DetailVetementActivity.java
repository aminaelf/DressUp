/*
 * Projet : DressUp
 * Fichier : DetailVetementActivity.java
 * Description : Affiche les informations d'un vêtement, avec un PopupMenu pour le modifier
 *               ou le supprimer (suppression confirmée par un AlertDialog)
 * Responsable(s) :
 * - EL MACHHABI Wissal
 */
package com.emsi.dressup.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.PopupMenu;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.emsi.dressup.R;
import com.emsi.dressup.data.DataRepository;
import com.emsi.dressup.models.Vetement;

public class DetailVetementActivity extends AppCompatActivity {

    private int idVetement;
    private Vetement vetement;

    private ImageView imgDetail;
    private TextView tvNom, tvMarque, tvCategorie, tvCouleur, tvSaison, tvOccasions;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail_vetement);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        // 1. Récupérer l'identifiant envoyé par la garde-robe
        idVetement = getIntent().getIntExtra("idVetement", -1);

        imgDetail = findViewById(R.id.imgDetail);
        tvNom = findViewById(R.id.tvDetailNom);
        tvMarque = findViewById(R.id.tvDetailMarque);
        tvCategorie = findViewById(R.id.tvDetailCategorie);
        tvCouleur = findViewById(R.id.tvDetailCouleur);
        tvSaison = findViewById(R.id.tvDetailSaison);
        tvOccasions = findViewById(R.id.tvDetailOccasions);

        // 2. Le bouton "Options" ouvre le PopupMenu
        Button btnOptions = findViewById(R.id.btnOptions);
        btnOptions.setOnClickListener(v -> afficherPopupMenu(btnOptions));
    }

    // onResume : on (ré)affiche les informations, par exemple après une modification
    @Override
    protected void onResume() {
        super.onResume();
        vetement = DataRepository.getVetementParId(idVetement);
        if (vetement == null) {
            finish(); // le vêtement n'existe plus
            return;
        }
        imgDetail.setImageResource(vetement.getImage());
        tvNom.setText(vetement.getNom());
        tvMarque.setText(vetement.getMarque());
        tvCategorie.setText(getString(R.string.detail_categorie, vetement.getCategorie()));
        tvCouleur.setText(getString(R.string.detail_couleur, vetement.getCouleur()));
        tvSaison.setText(getString(R.string.detail_saison, vetement.getSaison()));
        tvOccasions.setText(getString(R.string.detail_occasions, vetement.getOccasions()));
    }

    private void afficherPopupMenu(Button ancre) {
        PopupMenu popup = new PopupMenu(this, ancre);
        popup.getMenuInflater().inflate(R.menu.popup_vetement, popup.getMenu());

        popup.setOnMenuItemClickListener(item -> {
            if (item.getItemId() == R.id.popup_modifier) {
                // Ouvrir le formulaire en mode modification
                Intent intent = new Intent(DetailVetementActivity.this, AjoutVetementActivity.class);
                intent.putExtra("idVetement", idVetement);
                startActivity(intent);
                return true;
            } else if (item.getItemId() == R.id.popup_supprimer) {
                confirmerSuppression();
                return true;
            }
            return false;
        });

        popup.show();
    }

    // AlertDialog de confirmation avant de supprimer le vêtement
    private void confirmerSuppression() {
        new AlertDialog.Builder(this)
                .setTitle(R.string.dialog_suppression_titre)
                .setMessage(getString(R.string.dialog_suppression_message, vetement.getNom()))
                .setPositiveButton(R.string.supprimer, (dialog, which) -> {
                    DataRepository.supprimerVetement(vetement);
                    Toast.makeText(this, R.string.msg_vetement_supprime, Toast.LENGTH_SHORT).show();
                    finish(); // retour à la garde-robe, qui actualise sa liste
                })
                .setNegativeButton(R.string.btn_annuler, null)
                .show();
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
