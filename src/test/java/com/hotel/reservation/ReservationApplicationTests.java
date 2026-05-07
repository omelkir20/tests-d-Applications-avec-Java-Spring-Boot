package com.hotel.reservation;

import com.hotel.reservation.service.ReservationService;
import org.junit.jupiter.api.*;
import java.time.LocalDate;
import static org.assertj.core.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.*;

class ReservationServiceTest {

	ReservationService service;

	@BeforeEach
	void setUp() {
		service = new ReservationService();
	}

	// --- calculerPrixTotal ---

	@Test
	@DisplayName("Séjour 3 nuits → prix plein sans remise")
	void calculerPrixTotal_sejourCourt_devrait_appliquer_prixPlein() {
		double result = service.calculerPrixTotal(100.0, 3);
		assertThat(result).isEqualTo(300.0);
	}

	@Test
	@DisplayName("Séjour 7 nuits → remise 10% appliquée")
	void calculerPrixTotal_sejourLong_devrait_appliquer_remise() {
		double result = service.calculerPrixTotal(100.0, 7);
		assertThat(result).isEqualTo(630.0);
	}

	@Test
	@DisplayName("Prix négatif → IllegalArgumentException")
	void calculerPrixTotal_prixNegatif_devrait_lancerException() {
		assertThrows(IllegalArgumentException.class,
				() -> service.calculerPrixTotal(-50.0, 3));
	}

	// --- verifierDisponibilite ---

	@Test
	@DisplayName("Dates valides → retourne true")
	void verifierDisponibilite_datesValides_devrait_retournerTrue() {
		boolean result = service.verifierDisponibilite(
				LocalDate.now(), LocalDate.now().plusDays(3));
		assertThat(result).isTrue();
	}

	@Test
	@DisplayName("Date null → IllegalArgumentException")
	void verifierDisponibilite_dateNull_devrait_lancerException() {
		assertThrows(IllegalArgumentException.class,
				() -> service.verifierDisponibilite(null, LocalDate.now()));
	}

	// --- genererCodeConfirmation ---

	@Test
	@DisplayName("Code confirmation format HOTEL-XXXXXX")
	void genererCodeConfirmation_devrait_retournerFormatValide() {
		String code = service.genererCodeConfirmation();
		assertThat(code).startsWith("HOTEL-");
		assertThat(code).hasSize(12);
		assertThat(code).matches("HOTEL-\\d{6}");
	}
}
