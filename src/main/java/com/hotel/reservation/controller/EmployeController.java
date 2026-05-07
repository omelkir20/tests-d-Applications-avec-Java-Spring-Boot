package com.hotel.reservation.controller;

import com.hotel.reservation.dto.EmployeDTO;
import com.hotel.reservation.exception.EmploiNotFoundException;
import com.hotel.reservation.model.Employe;
import com.hotel.reservation.service.EmployeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employes")
public class EmployeController {

    private final EmployeService service;

    public EmployeController(EmployeService service) {
        this.service = service;
    }

    @GetMapping
    public List<Employe> listerTous() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Employe> trouverParId(@PathVariable Long id) {

        return service.findById(id)
                .map(ResponseEntity::ok)
                .orElseThrow(() ->
                        new EmploiNotFoundException("Non trouvé : " + id));
    }

    @PostMapping
    public ResponseEntity<Employe> creer(
            @Valid @RequestBody EmployeDTO dto) {

        Employe e = service.create(dto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(e);
    }
}