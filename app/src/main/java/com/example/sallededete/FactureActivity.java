package com.example.sallededete;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class FactureActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_facture);

        // 1. Récupérer les vues
        TextView txtfclient = findViewById(R.id.txtfclient);
        TextView txtftotal = findViewById(R.id.txtftotal);
        TextView txtfpaye = findViewById(R.id.txtfpaye);
        TextView txtfreste = findViewById(R.id.txtfreste);
        TextView txtfhisto = findViewById(R.id.txtfhisto);
        Button btnRetour = findViewById(R.id.btnretour);

        // 2. Récupérer le numéro de facture envoyé par l'écran 1
        int id = getIntent().getIntExtra("idFacture", -1);
        Facture f = DataStore.chercherParId(id);

        // 3. Afficher la facture
        if (f != null) {
            txtfclient.setText("Facture N°" + f.getId() + " - Client : " + f.getClient());
            txtftotal.setText("Prix total : " + f.getTotal() + " TND");
            txtfpaye.setText("Déjà payé : " + f.getTotalPaye() + " TND");

            if (f.getReste() <= 0) {
                txtfreste.setText("Facture soldée");
            } else {
                txtfreste.setText("Reste à payer : " + f.getReste() + " TND");
            }

            // 4. Construire l'historique des paiements
            String histo = "Historique :\n";
            int numero = 1;
            for (Paiement p : f.getPaiements()) {
                histo = histo + numero + ". " + p.getType() + " | " + p.getMode();
                if (!p.getCarte4().equals("")) {
                    histo = histo + " (**** " + p.getCarte4() + ")";
                }
                histo = histo + " : " + p.getMontant() + " TND\n";
                numero = numero + 1;
            }
            txtfhisto.setText(histo);
        }

        // 5. Bouton Retour : termine cet écran
        btnRetour.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                finish();
            }
        });
    }
}
