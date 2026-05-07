package com.hotel.reservation;


import com.hotel.reservation.dto.EmployeDTO;
import com.hotel.reservation.model.Employe;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.springframework.boot.test.context.SpringBootTest.WebEnvironment.RANDOM_PORT;

@SpringBootTest(webEnvironment = RANDOM_PORT)
class EmployeApiE2ETest extends AbstractIntegrationTest {

    @Autowired
    TestRestTemplate restTemplate;

    @Test
    void creerEtRecupererEmploye_devrait_persister() {
        // 1. Créer
        EmployeDTO dto = new EmployeDTO("Salah", "Informatique", 3500);
        ResponseEntity<Employe> createResp =
                restTemplate.postForEntity("/api/employes", dto, Employe.class);

        assertThat(createResp.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        Long id = createResp.getBody().getId();

        // 2. Récupérer
        ResponseEntity<Employe> getResp =
                restTemplate.getForEntity("/api/employes/" + id, Employe.class);

        assertThat(getResp.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(getResp.getBody().getNom()).isEqualTo("Salah");
    }

    @Test
    void supprimerEmploye_devrait_retourner404ensuite() {
        // Créer
        EmployeDTO dto = new EmployeDTO("Eya", "RH", 2800);
        ResponseEntity<Employe> createResp =
                restTemplate.postForEntity("/api/employes", dto, Employe.class);
        Long id = createResp.getBody().getId();

        // Supprimer
        restTemplate.delete("/api/employes/" + id);

        // Vérifier 404
        ResponseEntity<String> getResp =
                restTemplate.getForEntity("/api/employes/" + id, String.class);
        assertThat(getResp.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
    }
}
