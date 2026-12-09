package com.example.gestionsalles;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ListeSalles extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_liste_salles);

        TextView txtliste = findViewById(R.id.txtliste);
        Button btnretour = findViewById(R.id.btnretour);

        if (Salle.liste.isEmpty()) {
            txtliste.setText(R.string.msg_vide);
        } else {
            String texte = "";
            for (Salle s : Salle.liste) {
                texte += getString(R.string.salle_nom) + " : " + s.nom + "\n"
                        + getString(R.string.salle_capacite) + " : " + s.capacite + "\n"
                        + getString(R.string.salle_prix) + " : " + s.prix + "\n"
                        + getString(R.string.salle_equipements) + " : " + s.equipements + "\n\n";
            }
            txtliste.setText(texte);
        }

        btnretour.setOnClickListener(v -> finish());
    }
}