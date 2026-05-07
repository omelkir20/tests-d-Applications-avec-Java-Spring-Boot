package com.hotel.reservation.controller;

import jakarta.persistence.EntityManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class DemoVulnerabilitesController {

    @Autowired
    EntityManager em;

    // FAILLE 1 : Injection SQL
    @GetMapping("/search")
    public List rechercher(@RequestParam String nom) {
        return em.createQuery("SELECT e FROM Employe e WHERE e.nom = '" + nom + "'")
                .getResultList();  // ← VULNERABLE
    }

    // FAILLE 2 : Secret en dur
    private static final String API_SECRET = "MonSecretSuperConfidentiel123!";
}
