package tn.esprit.asi.autoloc.controllers;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.asi.autoloc.dto.ReservationDTO;
import tn.esprit.asi.autoloc.entities.Reservation;
import tn.esprit.asi.autoloc.entities.StatutReservation;
import tn.esprit.asi.autoloc.services.IReservationService;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ReservationControllerTest {

    @Mock
    private IReservationService ires;

    @InjectMocks
    private ReservationController controller;

    @Test
    void ajouterR_copieLesChamps() {
        ReservationDTO dto = new ReservationDTO();
        dto.setDateDebut(LocalDate.of(2026, 12, 1));
        dto.setDateFin(LocalDate.of(2026, 12, 5));
        when(ires.ajouterReservation(any(Reservation.class)))
                .thenAnswer(inv -> inv.getArgument(0));

        Reservation result = controller.ajouterR(dto);

        assertEquals(LocalDate.of(2026, 12, 1), result.getDateDebut());
        assertEquals(LocalDate.of(2026, 12, 5), result.getDateFin());
    }

    @Test
    void modifierReservation_metAJourLesChamps() {
        Reservation existante = new Reservation();
        ReservationDTO dto = new ReservationDTO();
        dto.setIdReservation(1L);
        dto.setDateDebut(LocalDate.of(2026, 12, 10));
        dto.setDateFin(LocalDate.of(2026, 12, 15));
        when(ires.reservationParId(1L)).thenReturn(existante);
        when(ires.modifierReservation(existante)).thenReturn(existante);

        Reservation result = controller.modifierReservation(dto);

        assertEquals(LocalDate.of(2026, 12, 10), result.getDateDebut());
    }

    @Test
    void supprimerListeEtParId_appellentLeService() {
        when(ires.afficherListe()).thenReturn(List.of(new Reservation()));
        when(ires.reservationParId(2L)).thenReturn(new Reservation());

        controller.supprimerReservation(5L);

        verify(ires).supprimerReservation(5L);
        assertEquals(1, controller.afficherListe().size());
        assertEquals(Reservation.class, controller.reservationParId(2L).getClass());
    }

    @Test
    void ajouterListeEtRecherches_appellentLeService() {
        when(ires.ajouterListe(any())).thenReturn(List.of(new Reservation()));
        when(ires.selectRByDB(LocalDate.of(2026, 12, 1))).thenReturn(new Reservation());
        when(ires.selectByFinEtStatut(any(), any(), any())).thenReturn(List.of(new Reservation()));
        when(ires.findReservationsByEquipement("GPS")).thenReturn(List.of(new Reservation()));

        assertEquals(1, controller.ajouterListe(List.of(new Reservation())).size());
        assertEquals(Reservation.class, controller.selectRByDB(LocalDate.of(2026, 12, 1)).getClass());
        assertEquals(1, controller.selectByFinEtStatut(
                LocalDate.of(2026, 12, 1), LocalDate.of(2026, 12, 5), StatutReservation.values()[0]).size());
        assertEquals(1, controller.findReservationsByEquipement("GPS").size());
    }
}