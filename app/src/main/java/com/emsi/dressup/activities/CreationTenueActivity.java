/*
 * Projet : DressUp
 * Fichier : CreationTenueActivity.java
 * Description : Création d'une tenue : choix d'un haut, d'un bas et de chaussures (Spinner),
 *               puis choix de la date (DatePickerDialog) et de l'heure (TimePickerDialog)
 * Responsable(s) :
 * - EL OUARDI Salma
 */
package com.emsi.dressup.activities;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.emsi.dressup.R;
import com.emsi.dressup.data.DataRepository;
import com.emsi.dressup.models.Tenue;
import com.emsi.dressup.models.Vetement;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Locale;

public class CreationTenueActivity extends AppCompatActivity {

    private EditText etNomTenue;
    private Spinner spHaut, spBas, spChaussures;
    private TextView tvDate, tvHeure;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_creation_tenue);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        etNomTenue = findViewById(R.id.etNomTenue);
        spHaut = findViewById(R.id.spHaut);
        spBas = findViewById(R.id.spBas);
        spChaussures = findViewById(R.id.spChaussures);
        tvDate = findViewById(R.id.tvDate);
        tvHeure = findViewById(R.id.tvHeure);
        Button btnEnregistrer = findViewById(R.id.btnEnregistrerTenue);

        // 1. Remplir chaque Spinner avec les vêtements de la bonne catégorie
        remplirSpinner(spHaut, "Haut", findViewById(R.id.imgHaut));
        remplirSpinner(spBas, "Bas", findViewById(R.id.imgBas));
        remplirSpinner(spChaussures, "Chaussures", findViewById(R.id.imgChaussures));

        // 2. Choix de la date et de l'heure
        tvDate.setOnClickListener(v -> choisirDate());
        tvHeure.setOnClickListener(v -> choisirHeure());

        // 3. Enregistrement de la tenue
        btnEnregistrer.setOnClickListener(v -> enregistrerTenue());
    }

    // Remplit un Spinner avec les vêtements d'une catégorie ;
    // quand on choisit un vêtement, son image s'affiche dans l'aperçu
    private void remplirSpinner(Spinner spinner, String categorie, ImageView imageApercu) {
        ArrayList<Vetement> liste = DataRepository.getVetementsParCategorie(categorie);
        ArrayAdapter<Vetement> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, liste);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);

        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                Vetement vetement = (Vetement) parent.getItemAtPosition(position);
                imageApercu.setImageResource(vetement.getImage());
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });
    }

    private void choisirDate() {
        Calendar c = Calendar.getInstance();
        new DatePickerDialog(this, (view, annee, mois, jour) -> {
            String date = String.format(Locale.FRANCE, "%02d/%02d/%d", jour, mois + 1, annee);
            tvDate.setText(date);
        }, c.get(Calendar.YEAR), c.get(Calendar.MONTH), c.get(Calendar.DAY_OF_MONTH)).show();
    }

    private void choisirHeure() {
        Calendar c = Calendar.getInstance();
        new TimePickerDialog(this, (view, heure, minute) -> {
            String texte = String.format(Locale.FRANCE, "%02d:%02d", heure, minute);
            tvHeure.setText(texte);
        }, c.get(Calendar.HOUR_OF_DAY), c.get(Calendar.MINUTE), true).show();
    }

    private void enregistrerTenue() {
        String nom = etNomTenue.getText().toString().trim();
        String date = tvDate.getText().toString();
        String heure = tvHeure.getText().toString();

        Vetement haut = (Vetement) spHaut.getSelectedItem();
        Vetement bas = (Vetement) spBas.getSelectedItem();
        Vetement chaussures = (Vetement) spChaussures.getSelectedItem();

        // Vérifications
        if (nom.isEmpty()) {
            etNomTenue.setError(getString(R.string.erreur_champ_obligatoire));
            return;
        }
        if (haut == null || bas == null || chaussures == null) {
            Toast.makeText(this, R.string.erreur_vetements_manquants, Toast.LENGTH_LONG).show();
            return;
        }
        if (date.isEmpty() || heure.isEmpty()) {
            Toast.makeText(this, R.string.erreur_date_heure, Toast.LENGTH_SHORT).show();
            return;
        }

        // Ajouter la tenue dans la liste
        DataRepository.tenues.add(new Tenue(nom, haut, bas, chaussures, date, heure));

        // Ouvrir la liste des tenues en envoyant le nom de la nouvelle tenue
        Intent intent = new Intent(CreationTenueActivity.this, TenuesActivity.class);
        intent.putExtra("nomTenue", nom);
        startActivity(intent);
        finish();
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
