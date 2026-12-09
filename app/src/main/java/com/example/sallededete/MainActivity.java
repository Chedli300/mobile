package com.example.sallededete;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. Récupérer les vues de l'écran
        final EditText edtClient = findViewById(R.id.editTextclient);
        final EditText edtTotal = findViewById(R.id.editTexttotal);
        final EditText edtMontant = findViewById(R.id.editTextmontant);
        final EditText edtNumCarte = findViewById(R.id.editTextnumcarte);
        final EditText edtExpiration = findViewById(R.id.editTextexpiration);
        final EditText edtCvv = findViewById(R.id.editTextcvv);
        final EditText edtEmail = findViewById(R.id.editTextemail);

        final TextView txtClient = findViewById(R.id.txtclient);
        final TextView txtTotal = findViewById(R.id.txttotal);
        final TextView txtMontant = findViewById(R.id.txtmontant);
        final TextView txtFormVal = findViewById(R.id.txtformval);
        final TextView txtNumCarte = findViewById(R.id.txtnumcarte);
        final TextView txtExpiration = findViewById(R.id.txtexpiration);
        final TextView txtCvv = findViewById(R.id.txtcvv);
        final TextView txtEmail = findViewById(R.id.txtemail);

        final CheckBox cbxAvance = findViewById(R.id.cbxAvance);
        final RadioButton rbEspeces = findViewById(R.id.rbEspeces);
        final RadioButton rbCarte = findViewById(R.id.rbCarte);
        final RadioButton rbEnLigne = findViewById(R.id.rbEnLigne);
        final LinearLayout layoutCarte = findViewById(R.id.layoutCarte);
        final LinearLayout layoutEnLigne = findViewById(R.id.layoutEnLigne);

        Button btnPayer = findViewById(R.id.btnpayer);
        Button btnFactures = findViewById(R.id.btnfactures);

        // 2. Choix du mode : on montre ou on cache les champs
        rbEspeces.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                layoutCarte.setVisibility(View.GONE);
                layoutEnLigne.setVisibility(View.GONE);
            }
        });

        rbCarte.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                layoutCarte.setVisibility(View.VISIBLE);
                layoutEnLigne.setVisibility(View.GONE);
            }
        });

        rbEnLigne.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                layoutCarte.setVisibility(View.GONE);
                layoutEnLigne.setVisibility(View.VISIBLE);
            }
        });

        // 3. Bouton "Consulter les factures"
        btnFactures.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, ListeFacturesActivity.class);
                startActivity(intent);
            }
        });

        // 4. Bouton "Enregistrer le paiement"
        btnPayer.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {

                String client = edtClient.getText().toString().trim();
                String totalStr = edtTotal.getText().toString().trim();
                String montantStr = edtMontant.getText().toString().trim();

                // Chercher si le client a déjà une facture
                Facture facture = DataStore.chercher(client);

                boolean valid = true;

                // --- Vérifier les champs vides ---
                if (client.matches("")) {
                    txtClient.setText(R.string.err_requis);
                    valid = false;
                } else {
                    txtClient.setText("");
                }

                if (facture == null && totalStr.matches("")) {
                    txtTotal.setText(R.string.err_requis);
                    valid = false;
                } else {
                    txtTotal.setText("");
                }

                if (montantStr.matches("")) {
                    txtMontant.setText(R.string.err_requis);
                    valid = false;
                } else {
                    txtMontant.setText("");
                }

                // --- Mode de paiement ---
                String mode = "Espèces";
                String carte4 = "";

                if (rbCarte.isChecked()) {
                    mode = "Carte bancaire";

                    String numCarte = edtNumCarte.getText().toString();
                    String expiration = edtExpiration.getText().toString();
                    String cvv = edtCvv.getText().toString();

                    if (numCarte.length() != 16) {
                        txtNumCarte.setText(R.string.err_numcarte);
                        valid = false;
                    } else {
                        txtNumCarte.setText("");
                        carte4 = numCarte.substring(12);
                    }

                    if (expiration.length() != 5) {
                        txtExpiration.setText(R.string.err_expiration);
                        valid = false;
                    } else {
                        txtExpiration.setText("");
                    }

                    if (cvv.length() != 3) {
                        txtCvv.setText(R.string.err_cvv);
                        valid = false;
                    } else {
                        txtCvv.setText("");
                    }
                }

                if (rbEnLigne.isChecked()) {
                    mode = "En ligne";

                    String email = edtEmail.getText().toString();

                    if (!email.contains("@")) {
                        txtEmail.setText(R.string.err_email);
                        valid = false;
                    } else {
                        txtEmail.setText("");
                    }
                }

                // S'il y a une erreur, on s'arrête
                if (valid == false) {
                    return;
                }

                // --- Vérifier le montant ---
                double montant = Double.parseDouble(montantStr);
                double reste;

                if (facture != null) {
                    reste = facture.getReste();
                } else {
                    reste = Double.parseDouble(totalStr);
                }

                if (montant <= 0) {
                    txtFormVal.setText(R.string.err_zero);
                    return;
                }

                if (montant > reste) {
                    txtFormVal.setText(R.string.err_montant);
                    return;
                }

                txtFormVal.setText("");

                // --- Créer la facture si elle n'existe pas ---
                if (facture == null) {
                    double total = Double.parseDouble(totalStr);
                    facture = new Facture(DataStore.compteur, client, total);
                    DataStore.compteur = DataStore.compteur + 1;
                    DataStore.factures.add(facture);
                }

                // --- Avance ou paiement ? ---
                String type = "Paiement";
                if (cbxAvance.isChecked()) {
                    type = "Avance";
                }

                // --- Enregistrer le paiement ---
                facture.ajouterPaiement(new Paiement(montant, type, mode, "Aujourd'hui", carte4));

                if (mode.equals("En ligne")) {
                    Toast.makeText(MainActivity.this, R.string.msg_accepte, Toast.LENGTH_SHORT).show();
                }

                // --- Ouvrir la facture ---
                Intent intent = new Intent(MainActivity.this, FactureActivity.class);
                intent.putExtra("idFacture", facture.getId());
                startActivity(intent);

                // Vider le montant pour le prochain paiement
                edtMontant.setText("");
            }
        });
    }
}
