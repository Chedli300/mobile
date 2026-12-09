package com.example.gestionsalles;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class Dashboard extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        // Récupérer le nom envoyé par le login
        TextView txt = findViewById(R.id.txtbienvenue);
        String user = getIntent().getStringExtra("user");
        txt.setText(getString(R.string.bienvenue) + " " + user + " !");

        Button btnajouter = findViewById(R.id.btnajouter);
        Button btnconsulter = findViewById(R.id.btnconsulter);
        Button btngerer = findViewById(R.id.btngerer);
        Button btndeconnecter = findViewById(R.id.btndeconnecter);

        btnajouter.setOnClickListener(v ->
                startActivity(new Intent(Dashboard.this, AjouterSalle.class)));

        btnconsulter.setOnClickListener(v ->
                startActivity(new Intent(Dashboard.this, ListeSalles.class)));

        btngerer.setOnClickListener(v ->
                startActivity(new Intent(Dashboard.this, GererSalle.class)));

        btndeconnecter.setOnClickListener(v -> {
            startActivity(new Intent(Dashboard.this, MainActivity.class));
            finish();
        });
    }
}