package com.example.sallededete;
import java.util.ArrayList;

public class DataStore {

    // Liste de toutes les factures (partagée par tous les écrans)
    public static ArrayList<Facture> factures = new ArrayList<>();

    // Numéro de la prochaine facture
    public static int compteur = 1;

    // Chercher une facture par nom de client
    public static Facture chercher(String client) {
        for (Facture f : factures) {
            if (f.getClient().equalsIgnoreCase(client)) {
                return f;
            }
        }
        return null;
    }

    // Chercher une facture par son numéro
    public static Facture chercherParId(int id) {
        for (Facture f : factures) {
            if (f.getId() == id) {
                return f;
            }
        }
        return null;
    }
}
