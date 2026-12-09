package com.example.sallededete;
import java.util.ArrayList;

public class Facture {

    private int id;
    private String client;
    private double total;
    private ArrayList<Paiement> paiements = new ArrayList<>();

    public Facture(int id, String client, double total) {
        this.id = id;
        this.client = client;
        this.total = total;
    }

    public int getId() { return id; }
    public String getClient() { return client; }
    public double getTotal() { return total; }
    public ArrayList<Paiement> getPaiements() { return paiements; }

    // Ajouter un paiement à cette facture
    public void ajouterPaiement(Paiement p) {
        paiements.add(p);
    }

    // Total déjà payé = somme de tous les paiements
    public double getTotalPaye() {
        double somme = 0;
        for (Paiement p : paiements) {
            somme = somme + p.getMontant();
        }
        return somme;
    }

    // CALCUL DU MONTANT RESTANT
    public double getReste() {
        return total - getTotalPaye();
    }

    public String getStatut() {
        if (getReste() <= 0) {
            return "Soldée";
        } else {
            return "En cours";
        }
    }

    // Texte affiché dans la liste des factures
    @Override
    public String toString() {
        return "Facture N°" + id + " - " + client
                + "\nTotal : " + total + " TND | Reste : " + getReste() + " TND"
                + "\nStatut : " + getStatut();
    }
}
