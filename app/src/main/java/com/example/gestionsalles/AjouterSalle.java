package com.example.gestionsalles;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class AjouterSalle extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ajouter_salle);

        EditText editNom = findViewById(R.id.editNom);
        EditText editCapacite = findViewById(R.id.editCapacite);
        EditText editPrix = findViewById(R.id.editPrix);
        EditText editEquipements = findViewById(R.id.editEquipements);
        TextView txtmsg = findViewById(R.id.txtmsg);
        Button btnvalider = findViewById(R.id.btnvalider);
        Button btnretour = findViewById(R.id.btnretour);

        btnvalider.setOnClickListener(v -> {
            String nom = editNom.getText().toString();
            String capacite = editCapacite.getText().toString();
            String prix = editPrix.getText().toString();
            String equipements = editEquipements.getText().toString();

            // Contrôle de saisie
            if (nom.isEmpty() || capacite.isEmpty() || prix.isEmpty() || equipements.isEmpty()) {
                txtmsg.setText(R.string.log_err_requis);
                return;
            }

            // Vérifier que le nom n'existe pas déjà
            for (Salle s : Salle.liste) {
                if (s.nom.equalsIgnoreCase(nom)) {
                    txtmsg.setText(R.string.msg_existe);
                    return;
                }
            }

            Salle.liste.add(new Salle(nom, capacite, prix, equipements));
            txtmsg.setText(R.string.msg_ajout);

            // Vider les champs
            editNom.setText("");
            editCapacite.setText("");
            editPrix.setText("");
            editEquipements.setText("");
        });

        btnretour.setOnClickListener(v -> finish());
    }
}