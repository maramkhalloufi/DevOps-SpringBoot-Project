package tn.esprit.asi.autoloc.controllers;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.asi.autoloc.dto.EquipementDTO;
import tn.esprit.asi.autoloc.entities.Equipement;
import tn.esprit.asi.autoloc.services.IEquipementService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EquipementControllerTest {

    @Mock
    private IEquipementService equipementService;

    @InjectMocks
    private EquipementController controller;

    @Test
    void ajouterEquipement_copieLeLibelle() {
        EquipementDTO dto = new EquipementDTO();
        dto.setLibelle("GPS");
        when(equipementService.ajouterEquipement(any(Equipement.class)))
                .thenAnswer(inv -> inv.getArgument(0));

        Equipement result = controller.ajouterEquipement(dto);

        assertEquals("GPS", result.getLibelle());
    }

    @Test
    void modifierEquipement_metAJourLibelle() {
        Equipement existant = new Equipement();
        existant.setLibelle("Ancien");
        EquipementDTO dto = new EquipementDTO();
        dto.setIdEquipement(1L);
        dto.setLibelle("Nouveau");
        when(equipementService.getEquipementById(1L)).thenReturn(existant);
        when(equipementService.modifierEquipement(existant)).thenReturn(existant);

        Equipement result = controller.modifierEquipement(dto);

        assertEquals("Nouveau", result.getLibelle());
    }

    @Test
    void supprimerEtListe_appellentLeService() {
        when(equipementService.afficherListe()).thenReturn(List.of(new Equipement()));

        controller.supprimerEquipement(5L);

        verify(equipementService).supprimerEquipement(5L);
        assertEquals(1, controller.afficherListe().size());
    }

    @Test
    void equipementParId_appelleLeService() {
        when(equipementService.equipementParId(3L)).thenReturn(new Equipement());

        assertEquals(Equipement.class, controller.equipementParId(3L).getClass());
    }
}