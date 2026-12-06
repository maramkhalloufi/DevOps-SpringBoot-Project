package tn.esprit.asi.autoloc.controllers;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.asi.autoloc.dto.ContratDTO;
import tn.esprit.asi.autoloc.entities.Contrat;
import tn.esprit.asi.autoloc.services.IContratService;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ContratControllerTest {

    @Mock
    private IContratService contratService;

    @InjectMocks
    private ContratController controller;

    @Test
    void ajouterContrat_copieLesChamps() {
        ContratDTO dto = new ContratDTO();
        dto.setDateSignature(LocalDate.of(2026, 12, 1));
        dto.setMontantTotal(new BigDecimal("500"));
        dto.setValide(true);
        when(contratService.ajouterContrat(any(Contrat.class)))
                .thenAnswer(inv -> inv.getArgument(0));

        Contrat result = controller.ajouterContrat(dto);

        assertEquals(new BigDecimal("500"), result.getMontantTotal());
        assertEquals(LocalDate.of(2026, 12, 1), result.getDateSignature());
        assertTrue(result.isValide());
    }

    @Test
    void modifierContrat_metAJourLesChamps() {
        Contrat existant = new Contrat();
        ContratDTO dto = new ContratDTO();
        dto.setIdContrat(1L);
        dto.setMontantTotal(new BigDecimal("800"));
        dto.setValide(true);
        when(contratService.contratParId(1L)).thenReturn(existant);
        when(contratService.modifierContrat(existant)).thenReturn(existant);

        Contrat result = controller.modifierContrat(dto);

        assertEquals(new BigDecimal("800"), result.getMontantTotal());
    }

    @Test
    void supprimerListeEtParId_appellentLeService() {
        when(contratService.afficherListe()).thenReturn(List.of(new Contrat()));
        when(contratService.contratParId(2L)).thenReturn(new Contrat());

        controller.supprimerContrat(5L);

        verify(contratService).supprimerContrat(5L);
        assertEquals(1, controller.afficherListe().size());
        assertEquals(Contrat.class, controller.contratParId(2L).getClass());
    }
}