package com.hotel.reservation.service;

import java.time.LocalDate;

public class ReservationService {

    public double calculerPrixTotal(double prixParNuit, int nombreNuits) {
        if (prixParNuit < 0) throw new IllegalArgumentException("Prix négatif interdit");
        double total = prixParNuit * nombreNuits;
        return nombreNuits >= 7 ? total * 0.9 : total;
    }

    public boolean verifierDisponibilite(LocalDate debut, LocalDate fin) {
        if (debut == null || fin == null)
            throw new IllegalArgumentException("Les dates ne peuvent pas être null");
        return fin.isAfter(debut);
    }

    public String genererCodeConfirmation() {
        int code = (int)(Math.random() * 900000) + 100000;
        return "HOTEL-" + code;
    }
}
