package com.hotel.reservation;

import com.hotel.reservation.model.Client;
import com.hotel.reservation.model.ClientNotFoundException;
import com.hotel.reservation.model.Facture;
import com.hotel.reservation.repository.ClientRepository;
import com.hotel.reservation.service.FacturationService;
import com.hotel.reservation.service.NotificationService;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.Optional;
import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class FacturationServiceTest {

    @Mock
    ClientRepository clientRepository;
    @Mock
    NotificationService notificationService;
    @InjectMocks
    FacturationService facturationService;

    @Test
    @DisplayName("Cas nominal : facture créée et email envoyé")
    void genererFacture_clientExistant_devrait_creerFacture() {
        // Arrange
        Client client = new Client(1L, "contact@acme.com");
        when(clientRepository.findById(1L)).thenReturn(Optional.of(client));

        // Act
        Facture facture = facturationService.genererFacture(1L, 250.0);

        // Assert
        assertThat(facture).isNotNull();
        assertThat(facture.getMontant()).isEqualTo(250.0);
    }

    @Test
    @DisplayName("Email envoyé une seule fois avec les bons arguments")
    void genererFacture_devrait_envoyerEmailUneSeuleFois() {
        Client client = new Client(1L, "contact@acme.com");
        when(clientRepository.findById(1L)).thenReturn(Optional.of(client));

        facturationService.genererFacture(1L, 250.0);

        verify(notificationService, times(1))
                .envoyerEmail("contact@acme.com", "Votre facture : 250.0€");
    }

    @Test
    @DisplayName("Client introuvable → exception, aucun email envoyé")
    void genererFacture_clientInexistant_devrait_lancerException() {
        when(clientRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> facturationService.genererFacture(99L, 100.0))
                .isInstanceOf(ClientNotFoundException.class);

        verify(notificationService, never()).envoyerEmail(any(), any());
    }
}
