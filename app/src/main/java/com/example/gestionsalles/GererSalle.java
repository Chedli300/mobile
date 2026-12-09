package com.example.gestionsalles;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class GererSalle extends AppCompatActivity {

    // La salle trouvée par la recherche
    Salle trouvee = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gerer_salle);

        EditText editNom = findViewById(R.id.editNom);
        EditText editCapacite = findViewById(R.id.editCapacite);
        EditText editPrix = findViewById(R.id.editPrix);
        EditText editEquipements = findViewById(R.id.editEquipements);
        TextView txtmsg = findViewById(R.id.txtmsg);
        Button btnchercher = findViewById(R.id.btnchercher);
        Button btnmodifier = findViewById(R.id.btnmodifier);
        Button btnsupprimer = findViewById(R.id.btnsupprimer);
        Button btnretour = findViewById(R.id.btnretour);

        btnchercher.setOnClickListener(v -> {
            trouvee = null;
            for (Salle s : Salle.liste) {
                if (s.nom.equalsIgnoreCase(editNom.getText().toString())) {
                    trouvee = s;
                }
            }

            if (trouvee == null) {
                txtmsg.setText(R.string.msg_introuvable);
                editCapacite.setText("");
                editPrix.setText("");
                editEquipements.setText("");
            } else {
                txtmsg.setText("");
                editCapacite.setText(trouvee.capacite);
                editPrix.setText(trouvee.prix);
                editEquipements.setText(trouvee.equipements);
            }
        });

        btnmodifier.setOnClickListener(v -> {
            if (trouvee == null) {
                txtmsg.setText(R.string.msg_introuvable);
                return;
            }

            String capacite = editCapacite.getText().toString();
            String prix = editPrix.getText().toString();
            String equipements = editEquipements.getText().toString();

            if (capacite.isEmpty() || prix.isEmpty() || equipements.isEmpty()) {
                txtmsg.setText(R.string.log_err_requis);
                return;
            }

            trouvee.capacite = capacite;
            trouvee.prix = prix;
            trouvee.equipements = equipements;
            txtmsg.setText(R.string.msg_modif);
        });

        btnsupprimer.setOnClickListener(v -> {
            if (trouvee == null) {
                txtmsg.setText(R.string.msg_introuvable);
                return;
            }

            Salle.liste.remove(trouvee);
            trouvee = null;
            txtmsg.setText(R.string.msg_suppr);
            editNom.setText("");
            editCapacite.setText("");
            editPrix.setText("");
            editEquipements.setText("");
        });

        btnretour.setOnClickListener(v -> finish());
    }
}