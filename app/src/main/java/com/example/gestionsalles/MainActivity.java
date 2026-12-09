package com.example.gestionsalles;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Récupérer les composants
        EditText userjava = findViewById(R.id.editTextusername);
        EditText pwdjava = findViewById(R.id.editTextPassword);
        TextView txtuserjava = findViewById(R.id.txtusername);
        TextView txtpwdjava = findViewById(R.id.txtpwd);
        TextView txtformjava = findViewById(R.id.txtformval);
        Button btnconnect = findViewById(R.id.btnconnect1);

        btnconnect.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String userstr = userjava.getText().toString();
                String pwdstr = pwdjava.getText().toString();
                boolean valid = true;
                txtformjava.setText("");

                // Contrôle de saisie
                if (userstr.matches("")) {
                    txtuserjava.setText(R.string.log_err_requis);
                    valid = false;
                } else {
                    txtuserjava.setText("");
                }

                if (pwdstr.matches("")) {
                    txtpwdjava.setText(R.string.log_err_requis);
                    valid = false;
                } else {
                    txtpwdjava.setText("");
                }

                // Vérifier login et mot de passe
                if (valid) {
                    if (userstr.matches("Admin") && pwdstr.matches("Admin")) {
                        Intent i = new Intent(MainActivity.this, Dashboard.class);
                        i.putExtra("user", userstr);
                        startActivity(i);
                        finish();
                    } else {
                        txtformjava.setText(R.string.log_err_cnx);
                    }
                }
            }
        });
    }
}