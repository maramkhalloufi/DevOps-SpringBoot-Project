package tn.esprit.asi.autoloc.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.asi.autoloc.dto.EquipementDTO;
import tn.esprit.asi.autoloc.entities.Equipement;
import tn.esprit.asi.autoloc.services.IEquipementService;

import java.util.List;

@RestController
@RequestMapping("/equipement")
@RequiredArgsConstructor
public class EquipementController {

    private final IEquipementService equipementService;

    @PostMapping("/ajouter")
    public Equipement ajouterEquipement(@RequestBody EquipementDTO dto) {
        Equipement equipement = new Equipement();
        equipement.setLibelle(dto.getLibelle());
        return equipementService.ajouterEquipement(equipement);
    }

    @PutMapping("/modifier")
    public Equipement modifierEquipement(@RequestBody EquipementDTO dto) {
        Equipement equipement = equipementService.getEquipementById(dto.getIdEquipement());
        equipement.setLibelle(dto.getLibelle());
        return equipementService.modifierEquipement(equipement);
    }

    @DeleteMapping("/supprimer/{id}")
    public void supprimerEquipement(@PathVariable Long id) {
        equipementService.supprimerEquipement(id);
    }

    @GetMapping("/liste")
    public List<Equipement> afficherListe() {
        return equipementService.afficherListe();
    }

    @GetMapping("/{id}")
    public Equipement equipementParId(@PathVariable Long id) {
        return equipementService.equipementParId(id);
    }
}