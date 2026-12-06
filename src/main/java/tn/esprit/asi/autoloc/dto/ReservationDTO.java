package tn.esprit.asi.autoloc.dto;

import lombok.Getter;
import lombok.Setter;
import tn.esprit.asi.autoloc.entities.StatutReservation;

import java.time.LocalDate;

@Getter
@Setter
public class ReservationDTO {
    private Long idReservation;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private StatutReservation statut;
}