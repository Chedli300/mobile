package com.example.sallededete;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ListeFacturesActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_liste_factures);

        // 1. Récupérer les vues
        ListView lvFactures = findViewById(R.id.lvFactures);
        TextView txtVide = findViewById(R.id.txtvide);

        // 2. Message affiché si la liste est vide
        lvFactures.setEmptyView(txtVide);

        // 3. Remplir la liste avec les factures
        ArrayAdapter<Facture> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1, DataStore.factures);
        lvFactures.setAdapter(adapter);

        // 4. Clic sur une facture : ouvrir son détail
        lvFactures.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Facture f = DataStore.factures.get(position);
                Intent intent = new Intent(ListeFacturesActivity.this, FactureActivity.class);
                intent.putExtra("idFacture", f.getId());
                startActivity(intent);
            }
        });
    }
}
