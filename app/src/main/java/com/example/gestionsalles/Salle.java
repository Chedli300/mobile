package com.example.gestionsalles;
import java.util.ArrayList;

public class Salle {
    String nom;
    String capacite;
    String prix;
    String equipements;

    // Liste partagée entre toutes les activités
    static ArrayList<Salle> liste = new ArrayList<>();

    public Salle(String nom, String capacite, String prix, String equipements) {
        this.nom = nom;
        this.capacite = capacite;
        this.prix = prix;
        this.equipements = equipements;
    }
}
