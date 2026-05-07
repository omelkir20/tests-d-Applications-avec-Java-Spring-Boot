package com.hotel.reservation.service;

import com.hotel.reservation.model.Client;
import com.hotel.reservation.model.ClientNotFoundException;
import com.hotel.reservation.model.Facture;
import com.hotel.reservation.repository.ClientRepository;
import org.springframework.stereotype.Service;

@Service
public class FacturationService {
    private final ClientRepository clientRepository;
    private final NotificationService notificationService;
    public FacturationService(ClientRepository clientRepository,

                              NotificationService notificationService) {

        this.clientRepository = clientRepository;
        this.notificationService = notificationService;
    }
    // Génère une facture pour un client existant et envoie une notification
    public Facture genererFacture(Long clientId, double montant) {
        Client client = clientRepository.findById(clientId)
                .orElseThrow(() -> new ClientNotFoundException("Client introuvable : " +

                        clientId));
        Facture facture = new Facture(client, montant);
        notificationService.envoyerEmail(client.getEmail(), "Votre facture : " +
                montant + "€");
        return facture;
    }
}