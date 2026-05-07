package com.hotel.reservation.repository;

import com.hotel.reservation.model.Client;

import java.util.Optional;

public interface ClientRepository {
    Optional<Client> findById(Long id);
}