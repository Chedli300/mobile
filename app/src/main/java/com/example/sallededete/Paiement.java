package com.example.sallededete;

public class Paiement {

    private double montant;
    private String type;    // "Avance" ou "Paiement"
    private String mode;    // "Espèces", "Carte bancaire" ou "En ligne"
    private String date;
    private String carte4;  // 4 derniers chiffres de la carte (sinon vide)

    public Paiement(double montant, String type, String mode, String date, String carte4) {
        this.montant = montant;
        this.type = type;
        this.mode = mode;
        this.date = date;
        this.carte4 = carte4;
    }

    public double getMontant() { return montant; }
    public String getType() { return type; }
    public String getMode() { return mode; }
    public String getDate() { return date; }
    public String getCarte4() { return carte4; }
}
