/*
 * Projet : DressUp
 * Fichier : GardeRobeActivity.java
 * Description : Liste des vêtements (ListView + adaptateur) avec filtre par catégorie (Spinner).
 *               C'est aussi l'activité choisie pour tester le cycle de vie.
 * Responsable(s) :
 * - EL MACHHABI Wissal
 */
package com.emsi.dressup.activities;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ImageButton;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.emsi.dressup.R;
import com.emsi.dressup.adapters.VetementAdapter;
import com.emsi.dressup.data.DataRepository;
import com.emsi.dressup.models.Vetement;

import java.util.ArrayList;

public class GardeRobeActivity extends AppCompatActivity {

    // Étiquette utilisée pour filtrer les messages dans le Logcat
    private static final String TAG = "CycleDeVie";

    private final ArrayList<Vetement> listeAffichee = new ArrayList<>();
    private VetementAdapter adapter;
    private TextView tvNombre;
    private String categorieChoisie = "Toutes";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_garde_robe);
        Log.d(TAG, "onCreate");

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        // Après une rotation de l'écran, l'activité est recréée :
        // on récupère la catégorie qui avait été sauvegardée dans onSaveInstanceState
        if (savedInstanceState != null) {
            categorieChoisie = savedInstanceState.getString("categorie", "Toutes");
            Toast.makeText(this, getString(R.string.msg_rotation, categorieChoisie),
                    Toast.LENGTH_SHORT).show();
        }

        tvNombre = findViewById(R.id.tvNombre);

        // 1. La ListView et son adaptateur
        ListView lvVetements = findViewById(R.id.lvVetements);
        adapter = new VetementAdapter(this, listeAffichee);
        lvVetements.setAdapter(adapter);

        // Clic sur un vêtement : ouvrir son détail en envoyant son identifiant
        lvVetements.setOnItemClickListener((parent, view, position, id) -> {
            Vetement vetement = listeAffichee.get(position);
            Intent intent = new Intent(GardeRobeActivity.this, DetailVetementActivity.class);
            intent.putExtra("idVetement", vetement.getId());
            startActivity(intent);
        });

        // 2. Le Spinner de filtre (valeurs dans strings.xml : filtre_categories)
        Spinner spFiltre = findViewById(R.id.spFiltre);
        ArrayAdapter<CharSequence> adapterFiltre = ArrayAdapter.createFromResource(this,
                R.array.filtre_categories, android.R.layout.simple_spinner_item);
        adapterFiltre.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spFiltre.setAdapter(adapterFiltre);

        spFiltre.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                categorieChoisie = parent.getItemAtPosition(position).toString();
                actualiserListe();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });

        // 3. Bouton "+" : ajouter un vêtement (on envoie la catégorie du filtre)
        ImageButton btnAjouter = findViewById(R.id.btnAjouter);
        btnAjouter.setOnClickListener(v -> {
            Intent intent = new Intent(GardeRobeActivity.this, AjoutVetementActivity.class);
            intent.putExtra("categorie", categorieChoisie);
            startActivity(intent);
        });
    }

    // Recharge la liste selon le filtre et prévient l'adaptateur que les données ont changé
    private void actualiserListe() {
        listeAffichee.clear();
        listeAffichee.addAll(DataRepository.getVetementsParCategorie(categorieChoisie));
        adapter.notifyDataSetChanged();
        tvNombre.setText(getString(R.string.nb_vetements_affiches, listeAffichee.size()));
    }

    // Sauvegarde de la catégorie avant que l'activité soit détruite (rotation de l'écran)
    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("categorie", categorieChoisie);
        Log.d(TAG, "onSaveInstanceState : " + categorieChoisie);
    }

    // ----- Méthodes du cycle de vie -----

    @Override
    protected void onStart() {
        super.onStart();
        Log.d(TAG, "onStart : l'écran devient visible");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d(TAG, "onResume : l'utilisateur peut interagir");
        // Au retour de l'ajout, de la modification ou de la suppression : liste à jour
        actualiserListe();
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.d(TAG, "onPause : l'écran passe en arrière-plan");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.d(TAG, "onStop : l'écran n'est plus visible");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d(TAG, "onDestroy : l'activité est détruite");
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
