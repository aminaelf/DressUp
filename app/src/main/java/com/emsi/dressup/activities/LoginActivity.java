/*
 * Projet : DressUp
 * Fichier : LoginActivity.java
 * Description : Interface de connexion (premier écran de l'application)
 * Responsable(s) :
 * - EL FARISSI Amina
 */
package com.emsi.dressup.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.emsi.dressup.R;
import com.emsi.dressup.data.DataRepository;

public class LoginActivity extends AppCompatActivity {

    private EditText etEmail, etMotDePasse;
    private CheckBox cbSeSouvenir;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        // Pas de barre de titre sur l'écran de connexion
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        // 1. Récupérer les composants de l'interface
        etEmail = findViewById(R.id.etEmail);
        etMotDePasse = findViewById(R.id.etMotDePasse);
        cbSeSouvenir = findViewById(R.id.cbSeSouvenir);
        Button btnConnexion = findViewById(R.id.btnConnexion);
        TextView tvCreerCompte = findViewById(R.id.tvCreerCompte);

        // 2. Si on revient de l'inscription, l'e-mail est déjà rempli
        String emailRecu = getIntent().getStringExtra("email");
        if (emailRecu != null) {
            etEmail.setText(emailRecu);
        }

        // 3. Clic sur "Se connecter"
        btnConnexion.setOnClickListener(v -> seConnecter());

        // 4. Clic sur "Créer un compte" : ouvrir l'écran d'inscription
        tvCreerCompte.setOnClickListener(v -> {
            Intent intent = new Intent(LoginActivity.this, RegisterActivity.class);
            startActivity(intent);
        });
    }

    private void seConnecter() {
        String email = etEmail.getText().toString().trim();
        String motDePasse = etMotDePasse.getText().toString().trim();

        // Vérification des champs
        if (email.isEmpty() || !email.contains("@")) {
            etEmail.setError(getString(R.string.erreur_email));
            return;
        }
        if (motDePasse.length() < 4) {
            etMotDePasse.setError(getString(R.string.erreur_mot_de_passe));
            return;
        }

        if (cbSeSouvenir.isChecked()) {
            Toast.makeText(this, R.string.msg_se_souvenir, Toast.LENGTH_SHORT).show();
        }

        // Si l'e-mail n'est pas celui du compte connu, on prend le début de l'e-mail comme nom
        if (!email.equals(DataRepository.emailUtilisateur)) {
            DataRepository.nomUtilisateur = email.substring(0, email.indexOf("@"));
            DataRepository.emailUtilisateur = email;
        }

        // Ouvrir l'accueil en transmettant le nom de l'utilisateur
        Intent intent = new Intent(LoginActivity.this, AccueilActivity.class);
        intent.putExtra("nom", DataRepository.nomUtilisateur);
        startActivity(intent);
        finish(); // on ferme la connexion pour ne pas y revenir avec "Retour"
    }
}
