package com.hotel.reservation.service;

public interface NotificationService {
    void envoyerEmail(String destinataire, String message);
}