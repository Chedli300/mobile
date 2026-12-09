package com.example.mobile.reservation;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;

import com.example.mobile.R;

import java.util.Calendar;
import java.util.List;
import java.util.Locale;

public class ReservationActivity extends AppCompatActivity {

    private EditText edtClient, edtSalle, edtDate;
    private AppCompatButton btnAjouter, btnAnnuler;
    private ListView listView;
    private ReservationDB db;
    private int selectedId = -1;   // -1 = mode ajout, sinon mode modification

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reservation);

        edtClient = findViewById(R.id.edtClient);
        edtSalle = findViewById(R.id.edtSalle);
        edtDate = findViewById(R.id.edtDate);
        btnAjouter = findViewById(R.id.btnAjouter);
        btnAnnuler = findViewById(R.id.btnAnnuler);
        listView = findViewById(R.id.listReservations);

        db = new ReservationDB(this);
        db.open();

        // Calendrier
        edtDate.setOnClickListener(v -> {
            Calendar c = Calendar.getInstance();
            new DatePickerDialog(this, (view, y, m, d) ->
                    edtDate.setText(String.format(Locale.FRANCE, "%02d/%02d/%04d", d, m + 1, y)),
                    c.get(Calendar.YEAR), c.get(Calendar.MONTH), c.get(Calendar.DAY_OF_MONTH)).show();
        });

        // Ajouter (ou Enregistrer en mode modification)
        btnAjouter.setOnClickListener(v -> {
            Reservation r = lireFormulaire();
            if (r == null) return;

            if (selectedId == -1) {
                if (db.estDejaReservee(r.getSalle(), r.getDate())) {
                    Toast.makeText(this, "Salle déjà réservée à cette date", Toast.LENGTH_SHORT).show();
                    return;
                }
                db.insert(r);
            } else {
                if (db.estDejaReservee(r.getSalle(), r.getDate(), selectedId)) {
                    Toast.makeText(this, "Salle déjà réservée à cette date", Toast.LENGTH_SHORT).show();
                    return;
                }
                db.update(selectedId, r);
            }
            viderFormulaire();
            actualiser();
        });

        // Annuler : vide les champs
        btnAnnuler.setOnClickListener(v -> viderFormulaire());

        actualiser();
    }

    private Reservation lireFormulaire() {
        String client = edtClient.getText().toString().trim();
        String salle = edtSalle.getText().toString().trim();
        String date = edtDate.getText().toString().trim();
        if (client.isEmpty() || salle.isEmpty() || date.isEmpty()) {
            Toast.makeText(this, "Tous les champs sont obligatoires", Toast.LENGTH_SHORT).show();
            return null;
        }
        Reservation r = new Reservation();
        r.setClient(client);
        r.setSalle(salle);
        r.setDate(date);
        return r;
    }

    private void viderFormulaire() {
        edtClient.setText("");
        edtSalle.setText("");
        edtDate.setText("");
        selectedId = -1;
        btnAjouter.setText(R.string.res_ajouter);
    }

    private void actualiser() {
        List<Reservation> liste = db.getAll();
        listView.setAdapter(new ReservationAdapter(this, liste,
                new ReservationAdapter.MenuListener() {
                    @Override
                    public void onModifier(Reservation r) {
                        selectedId = r.getId();
                        edtClient.setText(r.getClient());
                        edtSalle.setText(r.getSalle());
                        edtDate.setText(r.getDate());
                        btnAjouter.setText(R.string.res_enregistrer);
                    }

                    @Override
                    public void onSupprimer(Reservation r) {
                        new AlertDialog.Builder(ReservationActivity.this)
                                .setTitle(R.string.res_confirm_titre)
                                .setMessage(getString(R.string.res_confirm_msg)
                                        + "\n\n" + r.getClient() + " • " + r.getSalle() + " • " + r.getDate())
                                .setPositiveButton(R.string.res_supprimer, (dialog, which) -> {
                                    db.delete(r.getId());
                                    if (selectedId == r.getId()) viderFormulaire();
                                    actualiser();
                                })
                                .setNegativeButton(R.string.res_non, null)
                                .show();
                    }
                }));
    }

    @Override
    protected void onDestroy() {
        db.close();
        super.onDestroy();
    }
}