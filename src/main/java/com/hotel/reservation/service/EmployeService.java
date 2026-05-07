package com.hotel.reservation.service;


import com.hotel.reservation.dto.EmployeDTO;
import com.hotel.reservation.model.Employe;

import java.util.List;
import java.util.Optional;

public interface EmployeService {

    List<Employe> findAll();

    Optional<Employe> findById(Long id);

    Employe create(EmployeDTO dto);
}