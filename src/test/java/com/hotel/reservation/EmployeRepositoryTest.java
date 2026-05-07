package com.hotel.reservation;


import com.hotel.reservation.model.Employe;
import com.hotel.reservation.repository.EmployeRepository;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import static org.assertj.core.api.Assertions.*;

@DataJpaTest
class EmployeRepositoryTest {

    @Autowired
    EmployeRepository repository;

    @BeforeEach
    void setUp() {
        repository.save(new Employe("Salah", "Informatique", 3500));
        repository.save(new Employe("Eya", "RH", 2800));
        repository.save(new Employe("Amar", "Informatique", 4200));
    }

    @Test
    void findByDepartement_informatique_devrait_retourner2Employes() {
        var result = repository.findByDepartement("Informatique");
        assertThat(result).hasSize(2);
        assertThat(result).extracting(Employe::getNom)
                .containsExactlyInAnyOrder("Salah", "Amar");
    }

    @Test
    void findBySalaireSuperieurA_seuil3000_devrait_exclureEya() {
        var result = repository.findBySalaireSuperieurA(3000.0);
        assertThat(result).hasSize(2);
        assertThat(result).extracting(Employe::getNom)
                .containsExactlyInAnyOrder("Salah", "Amar");
    }

    @Test
    void findByDepartement_comptabilite_devrait_retournerListeVide() {
        var result = repository.findByDepartement("Comptabilité");
        assertThat(result).isEmpty();
    }
}

