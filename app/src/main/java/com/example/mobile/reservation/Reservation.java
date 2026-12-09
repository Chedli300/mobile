package com.example.mobile.reservation;

public class Reservation {
    private int id;
    private String client;
    private String salle;
    private String date;
    private String statut;

    public Reservation() {}

    public Reservation(int id, String client, String salle, String date, String statut) {
        this.id = id;
        this.client = client;
        this.salle = salle;
        this.date = date;
        this.statut = statut;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getClient() { return client; }
    public void setClient(String client) { this.client = client; }
    public String getSalle() { return salle; }
    public void setSalle(String salle) { this.salle = salle; }
    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }
    public String getStatut() { return statut; }
    public void setStatut(String statut) { this.statut = statut; }
}