package tn.esprit.asi.autoloc.controllers;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.asi.autoloc.dto.EmployeDTO;
import tn.esprit.asi.autoloc.entities.Employe;
import tn.esprit.asi.autoloc.services.IEmployeService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EmployeControllerTest {

    @Mock
    private IEmployeService employeService;

    @InjectMocks
    private EmployeController controller;

    @Test
    void ajouterEmploye_copieLesChamps() {
        EmployeDTO dto = new EmployeDTO();
        dto.setNom("Ben");
        dto.setPrenom("Ali");
        when(employeService.ajouterEmploye(any(Employe.class)))
                .thenAnswer(inv -> inv.getArgument(0));

        Employe result = controller.ajouterEmploye(dto);

        assertEquals("Ben", result.getNom());
        assertEquals("Ali", result.getPrenom());
    }

    @Test
    void modifierEmploye_metAJourLesChamps() {
        Employe existant = new Employe();
        EmployeDTO dto = new EmployeDTO();
        dto.setIdEmploye(1L);
        dto.setNom("Nouveau");
        dto.setPrenom("Nom");
        when(employeService.getEmployeById(1L)).thenReturn(existant);
        when(employeService.modifierEmploye(existant)).thenReturn(existant);

        Employe result = controller.modifierEmploye(dto);

        assertEquals("Nouveau", result.getNom());
    }

    @Test
    void supprimerEtListe_appellentLeService() {
        when(employeService.afficherListe()).thenReturn(List.of(new Employe()));

        controller.supprimerEmploye(5L);

        verify(employeService).supprimerEmploye(5L);
        assertEquals(1, controller.afficherListe().size());
    }

    @Test
    void employeParId_appelleLeService() {
        when(employeService.employeParId(3L)).thenReturn(new Employe());

        assertEquals(Employe.class, controller.employeParId(3L).getClass());
    }
}