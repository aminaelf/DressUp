/*
 * Projet : DressUp
 * Fichier : AjoutVetementActivity.java
 * Description : Formulaire pour ajouter un nouveau vêtement ou modifier un vêtement existant
 * Responsable(s) :
 * - EL MACHHABI Wissal
 */
package com.emsi.dressup.activities;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.emsi.dressup.R;
import com.emsi.dressup.data.DataRepository;
import com.emsi.dressup.models.Vetement;

import java.util.ArrayList;
import java.util.Arrays;

public class AjoutVetementActivity extends AppCompatActivity {

    private EditText etNom, etMarque;
    private Spinner spCategorie, spCouleur;
    private RadioGroup rgSaison;
    private CheckBox cbTravail, cbSoiree, cbSport, cbDecontracte;
    private ImageView imgApercu;

    // null = ajout d'un nouveau vêtement / sinon = modification de ce vêtement
    private Vetement vetementAModifier = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ajout_vetement);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        // 1. Récupérer les composants
        imgApercu = findViewById(R.id.imgApercu);
        etNom = findViewById(R.id.etNomVetement);
        etMarque = findViewById(R.id.etMarque);
        spCategorie = findViewById(R.id.spCategorie);
        spCouleur = findViewById(R.id.spCouleur);
        rgSaison = findViewById(R.id.rgSaison);
        cbTravail = findViewById(R.id.cbTravail);
        cbSoiree = findViewById(R.id.cbSoiree);
        cbSport = findViewById(R.id.cbSport);
        cbDecontracte = findViewById(R.id.cbDecontracte);
        Button btnAnnuler = findViewById(R.id.btnAnnuler);
        Button btnEnregistrer = findViewById(R.id.btnEnregistrer);

        // 2. Quand la catégorie change, l'image d'aperçu change aussi
        spCategorie.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String categorie = parent.getItemAtPosition(position).toString();
                imgApercu.setImageResource(DataRepository.imagePourCategorie(categorie));
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });

        // 3. Mode modification ? (l'écran de détail envoie l'identifiant du vêtement)
        int idVetement = getIntent().getIntExtra("idVetement", -1);
        if (idVetement != -1) {
            vetementAModifier = DataRepository.getVetementParId(idVetement);
        }

        if (vetementAModifier != null) {
            setTitle(R.string.titre_modifier_vetement);
            remplirFormulaire(vetementAModifier);
        } else {
            // Mode ajout : présélectionner la catégorie reçue du filtre de la garde-robe
            String categorieRecue = getIntent().getStringExtra("categorie");
            if (categorieRecue != null) {
                selectionnerDansSpinner(spCategorie, R.array.categories, categorieRecue);
            }
        }

        // 4. Boutons
        btnAnnuler.setOnClickListener(v -> finish());
        btnEnregistrer.setOnClickListener(v -> enregistrer());
    }

    // Remplit tous les champs avec les informations du vêtement à modifier
    private void remplirFormulaire(Vetement v) {
        etNom.setText(v.getNom());
        etMarque.setText(v.getMarque());
        selectionnerDansSpinner(spCategorie, R.array.categories, v.getCategorie());
        selectionnerDansSpinner(spCouleur, R.array.couleurs, v.getCouleur());

        if (v.getSaison().equals(getString(R.string.saison_ete))) {
            rgSaison.check(R.id.rbEte);
        } else if (v.getSaison().equals(getString(R.string.saison_hiver))) {
            rgSaison.check(R.id.rbHiver);
        } else {
            rgSaison.check(R.id.rbToutes);
        }

        cbTravail.setChecked(v.getOccasions().contains(cbTravail.getText()));
        cbSoiree.setChecked(v.getOccasions().contains(cbSoiree.getText()));
        cbSport.setChecked(v.getOccasions().contains(cbSport.getText()));
        cbDecontracte.setChecked(v.getOccasions().contains(cbDecontracte.getText()));
    }

    // Sélectionne dans un Spinner la valeur donnée (si elle existe dans le tableau)
    private void selectionnerDansSpinner(Spinner spinner, int idTableau, String valeur) {
        String[] valeurs = getResources().getStringArray(idTableau);
        int position = Arrays.asList(valeurs).indexOf(valeur);
        if (position >= 0) {
            spinner.setSelection(position);
        }
    }

    private void enregistrer() {
        String nom = etNom.getText().toString().trim();
        String marque = etMarque.getText().toString().trim();

        if (nom.isEmpty()) {
            etNom.setError(getString(R.string.erreur_champ_obligatoire));
            return;
        }
        if (marque.isEmpty()) {
            marque = getString(R.string.sans_marque);
        }

        String categorie = spCategorie.getSelectedItem().toString();
        String couleur = spCouleur.getSelectedItem().toString();

        // Texte du RadioButton coché
        RadioButton rbChoisi = findViewById(rgSaison.getCheckedRadioButtonId());
        String saison = rbChoisi.getText().toString();

        // Texte de toutes les CheckBox cochées, séparées par une virgule
        ArrayList<String> occasions = new ArrayList<>();
        if (cbTravail.isChecked()) occasions.add(cbTravail.getText().toString());
        if (cbSoiree.isChecked()) occasions.add(cbSoiree.getText().toString());
        if (cbSport.isChecked()) occasions.add(cbSport.getText().toString());
        if (cbDecontracte.isChecked()) occasions.add(cbDecontracte.getText().toString());
        String texteOccasions = occasions.isEmpty()
                ? getString(R.string.aucune) : TextUtils.join(", ", occasions);

        if (vetementAModifier == null) {
            // Ajout d'un nouveau vêtement dans la liste
            DataRepository.ajouterVetement(nom, marque, categorie, couleur, saison, texteOccasions);
            Toast.makeText(this, R.string.msg_vetement_ajoute, Toast.LENGTH_SHORT).show();
        } else {
            // Modification du vêtement existant
            vetementAModifier.setNom(nom);
            vetementAModifier.setMarque(marque);
            vetementAModifier.setCategorie(categorie);
            vetementAModifier.setCouleur(couleur);
            vetementAModifier.setSaison(saison);
            vetementAModifier.setOccasions(texteOccasions);
            vetementAModifier.setImage(DataRepository.imagePourCategorie(categorie));
            Toast.makeText(this, R.string.msg_vetement_modifie, Toast.LENGTH_SHORT).show();
        }

        // Retour à l'écran précédent (sa liste sera actualisée dans onResume)
        finish();
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
