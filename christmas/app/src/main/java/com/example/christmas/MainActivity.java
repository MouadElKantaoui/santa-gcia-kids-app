package com.example.christmas;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

class PereNoel {
    private List<Enfant> enfants;

    public PereNoel() {
        enfants = new ArrayList<>();
    }

    public void ajouterEnfant(Enfant enfant) {
        enfants.add(enfant);
    }

    public Enfant trouverEnfantParNomUtilisateur(String nomUtilisateur) {
        for (Enfant enfant : enfants) {
            if (enfant.getNomUtilisateur().equals(nomUtilisateur)) {
                return enfant;
            }
        }
        return null;
    }
}

class Enfant {
    private String nom;
    private String prenom;
    private int age;
    private String pays;
    private String ville;
    private String nomUtilisateur;
    private String motDePasse;

    public Enfant(String nom, String prenom, int age, String pays, String ville, String nomUtilisateur, String motDePasse) {
        this.nom = nom;
        this.prenom = prenom;
        this.age = age;
        this.pays = pays;
        this.ville = ville;
        this.nomUtilisateur = nomUtilisateur;
        this.motDePasse = motDePasse;
    }

    public String getNomUtilisateur() {
        return nomUtilisateur;
    }

    public String getMotDePasse() {
        return motDePasse;
    }
}

public class MainActivity extends AppCompatActivity {
    private PereNoel pereNoel = new PereNoel();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button inscrireButton = findViewById(R.id.inscrireButton);
        inscrireButton.setOnClickListener(v -> {
            Enfant enfant = new Enfant("Jean", "Dupont", 10, "Canada", "Montréal", "jeandupont", "12345");
            pereNoel.ajouterEnfant(enfant);
            Toast.makeText(this, "Enfant inscrit !", Toast.LENGTH_SHORT).show();
        });

        Button connecterButton = findViewById(R.id.connecterButton);
        connecterButton.setOnClickListener(v -> {
            String nomUtilisateur = "jeandupont"; // Exemple
            String motDePasse = "12345"; // Exemple

            Enfant enfant = pereNoel.trouverEnfantParNomUtilisateur(nomUtilisateur);
            if (enfant != null && enfant.getMotDePasse().equals(motDePasse)) {
                Toast.makeText(this, "Connexion réussie !", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Nom d'utilisateur ou mot de passe incorrect !", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
