/*
 * Projet : DressUp
 * Fichier : RegisterActivity.java
 * Description : Interface d'inscription (création d'un compte)
 * Responsable(s) :
 * - EL FARISSI Amina
 */
package com.emsi.dressup.activities;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.emsi.dressup.R;
import com.emsi.dressup.data.DataRepository;

import java.util.Calendar;

public class RegisterActivity extends AppCompatActivity {

    private EditText etNom, etEmail, etMotDePasse, etConfirmation;
    private RadioButton rbFemme;
    private TextView tvDateNaissance;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        // Flèche de retour dans la barre de titre
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        etNom = findViewById(R.id.etNom);
        etEmail = findViewById(R.id.etEmail);
        etMotDePasse = findViewById(R.id.etMotDePasse);
        etConfirmation = findViewById(R.id.etConfirmation);
        rbFemme = findViewById(R.id.rbFemme);
        tvDateNaissance = findViewById(R.id.tvDateNaissance);
        Button btnInscrire = findViewById(R.id.btnInscrire);

        // Clic sur la date : ouvrir le calendrier
        tvDateNaissance.setOnClickListener(v -> choisirDate());

        // Clic sur "S'inscrire"
        btnInscrire.setOnClickListener(v -> sInscrire());
    }

    // Affiche un DatePickerDialog et écrit la date choisie dans le TextView
    private void choisirDate() {
        Calendar calendrier = Calendar.getInstance();
        DatePickerDialog dialog = new DatePickerDialog(this,
                (view, annee, mois, jour) -> {
                    // Les mois commencent à 0 (janvier = 0), donc on ajoute 1
                    String date = jour + "/" + (mois + 1) + "/" + annee;
                    tvDateNaissance.setText(date);
                },
                2005, calendrier.get(Calendar.MONTH), calendrier.get(Calendar.DAY_OF_MONTH));
        dialog.show();
    }

    private void sInscrire() {
        String nom = etNom.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String motDePasse = etMotDePasse.getText().toString();
        String confirmation = etConfirmation.getText().toString();

        // Vérification des champs, un par un
        if (nom.isEmpty()) {
            etNom.setError(getString(R.string.erreur_champ_obligatoire));
            return;
        }
        if (!email.contains("@")) {
            etEmail.setError(getString(R.string.erreur_email));
            return;
        }
        if (motDePasse.length() < 4) {
            etMotDePasse.setError(getString(R.string.erreur_mot_de_passe));
            return;
        }
        if (!motDePasse.equals(confirmation)) {
            etConfirmation.setError(getString(R.string.erreur_confirmation));
            return;
        }
        if (tvDateNaissance.getText().toString().isEmpty()) {
            Toast.makeText(this, R.string.erreur_date, Toast.LENGTH_SHORT).show();
            return;
        }

        // Enregistrer l'utilisateur (en mémoire pour l'instant)
        DataRepository.nomUtilisateur = nom;
        DataRepository.emailUtilisateur = email;

        String genre = rbFemme.isChecked() ? getString(R.string.genre_femme) : getString(R.string.genre_homme);
        Toast.makeText(this, getString(R.string.msg_compte_cree, genre), Toast.LENGTH_LONG).show();

        // Retour à la connexion avec l'e-mail déjà rempli
        Intent intent = new Intent(RegisterActivity.this, LoginActivity.class);
        intent.putExtra("email", email);
        intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
        startActivity(intent);
        finish();
    }

    // Clic sur la flèche de retour : fermer cet écran
    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
