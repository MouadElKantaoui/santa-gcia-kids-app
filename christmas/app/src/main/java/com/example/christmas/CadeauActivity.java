package com.example.christmas;

import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

class DemandeCadeau {
    private String type;
    private String nom;
    private String description;
    private double prix;

    public DemandeCadeau(String type, String nom, String description, double prix) {
        this.type = type;
        this.nom = nom;
        this.description = description;
        this.prix = prix;
    }

    public String getNom() {
        return nom;
    }

    public String getDescription() {
        return description;
    }
}

public class CadeauActivity extends AppCompatActivity {
    private List<DemandeCadeau> cadeaux = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cadeau);

        Button ajouterCadeauButton = findViewById(R.id.ajouterCadeauButton);
        ajouterCadeauButton.setOnClickListener(v -> {
            DemandeCadeau cadeau = new DemandeCadeau("Jouet", "Lego", "Un ensemble de Lego", 50.00);
            cadeaux.add(cadeau);
            Toast.makeText(this, "Cadeau ajouté !", Toast.LENGTH_SHORT).show();
        });

        Button afficherCadeauxButton = findViewById(R.id.afficherCadeauxButton);
        afficherCadeauxButton.setOnClickListener(v -> {
            for (DemandeCadeau cadeau : cadeaux) {
                Log.d("Cadeaux", cadeau.getNom() + " : " + cadeau.getDescription());
            }
            Toast.makeText(this, "Cadeaux affichés dans le log !", Toast.LENGTH_SHORT).show();
        });
    }
}
