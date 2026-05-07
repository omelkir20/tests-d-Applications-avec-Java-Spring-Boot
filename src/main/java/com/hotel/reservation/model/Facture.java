package com.hotel.reservation.model;

public class Facture {
    private Client client;
    private double montant;
    public Facture(Client client, double montant) {
        this.client = client; this.montant = montant;
    }
    public double getMontant() { return montant; }
}

