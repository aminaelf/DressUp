/*
 * Projet : DressUp
 * Fichier : TenuesActivity.java
 * Description : Liste des tenues créées (ListView + ArrayAdapter).
 *               Clic = voir la composition, appui long = supprimer la tenue.
 * Responsable(s) :
 * - EL OUARDI Salma
 */
package com.emsi.dressup.activities;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.emsi.dressup.R;
import com.emsi.dressup.data.DataRepository;
import com.emsi.dressup.models.Tenue;

public class TenuesActivity extends AppCompatActivity {

    private ArrayAdapter<Tenue> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tenues);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        // 1. Si on vient de créer une tenue, afficher un message avec son nom (getStringExtra)
        String nomTenue = getIntent().getStringExtra("nomTenue");
        if (nomTenue != null) {
            TextView tvMessage = findViewById(R.id.tvMessage);
            tvMessage.setText(getString(R.string.msg_tenue_ajoutee, nomTenue));
            tvMessage.setVisibility(View.VISIBLE);
        }

        // 2. La ListView avec un ArrayAdapter simple (le texte vient de Tenue.toString())
        ListView lvTenues = findViewById(R.id.lvTenues);
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1,
                DataRepository.tenues);
        lvTenues.setAdapter(adapter);
        lvTenues.setEmptyView(findViewById(R.id.tvListeVide));

        // 3. Clic : afficher la composition de la tenue
        lvTenues.setOnItemClickListener((parent, view, position, id) -> {
            Tenue tenue = DataRepository.tenues.get(position);
            String composition = getString(R.string.composition_tenue,
                    tenue.getHaut().getNom(),
                    tenue.getBas().getNom(),
                    tenue.getChaussures().getNom(),
                    tenue.getDate(),
                    tenue.getHeure());
            new AlertDialog.Builder(this)
                    .setTitle(tenue.getNom())
                    .setMessage(composition)
                    .setPositiveButton(R.string.ok, null)
                    .show();
        });

        // 4. Appui long : supprimer la tenue après confirmation
        lvTenues.setOnItemLongClickListener((parent, view, position, id) -> {
            Tenue tenue = DataRepository.tenues.get(position);
            new AlertDialog.Builder(this)
                    .setTitle(R.string.dialog_suppression_titre)
                    .setMessage(getString(R.string.dialog_suppression_message, tenue.getNom()))
                    .setPositiveButton(R.string.supprimer, (dialog, which) -> {
                        DataRepository.tenues.remove(tenue);
                        adapter.notifyDataSetChanged(); // actualiser l'affichage
                        Toast.makeText(this, R.string.msg_tenue_supprimee, Toast.LENGTH_SHORT).show();
                    })
                    .setNegativeButton(R.string.btn_annuler, null)
                    .show();
            return true;
        });
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
