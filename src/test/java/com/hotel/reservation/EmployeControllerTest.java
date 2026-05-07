package com.hotel.reservation;

import com.hotel.reservation.controller.EmployeController;
import com.hotel.reservation.exception.EmploiNotFoundException;
import com.hotel.reservation.model.Employe;
import com.hotel.reservation.service.EmployeService;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import java.util.*;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(EmployeController.class)
class EmployeControllerTest {

    @Autowired MockMvc mockMvc;
    @MockBean
    EmployeService service;

    @Test
    void listerTous_devrait_retourner200AvecListeEmployes() throws Exception {
        when(service.findAll()).thenReturn(List.of(
                new Employe("Salah", "Informatique", 3500),
                new Employe("Eya", "RH", 2800)
        ));

        mockMvc.perform(get("/api/employes"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].nom").value("Salah"))
                .andExpect(jsonPath("$.length()").value(2));
    }

    @Test
    void trouverParId_idInexistant_devrait_retourner404() throws Exception {
        when(service.findById(99L)).thenThrow(new EmploiNotFoundException("Non trouvé"));

        mockMvc.perform(get("/api/employes/99"))
                .andExpect(status().isNotFound());
    }

    @Test
    void creer_corpsInvalide_devrait_retourner400() throws Exception {
        mockMvc.perform(post("/api/employes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"nom\": \"\", \"salaire\": -500}"))
                .andExpect(status().isBadRequest());

        verify(service, never()).create(any());
    }
}
