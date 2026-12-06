package tn.esprit.asi.autoloc.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.asi.autoloc.dto.ContratDTO;
import tn.esprit.asi.autoloc.entities.Contrat;
import tn.esprit.asi.autoloc.services.IContratService;

import java.util.List;

@RestController
@RequestMapping("/contrat")
@RequiredArgsConstructor
public class ContratController {

    private final IContratService contratService;

    @PostMapping("/ajouter")
    public Contrat ajouterContrat(@RequestBody ContratDTO dto) {
        Contrat contrat = new Contrat();
        contrat.setDateSignature(dto.getDateSignature());
        contrat.setMontantTotal(dto.getMontantTotal());
        contrat.setValide(dto.isValide());
        return contratService.ajouterContrat(contrat);
    }

    @PutMapping("/modifier")
    public Contrat modifierContrat(@RequestBody ContratDTO dto) {
        Contrat contrat = contratService.contratParId(dto.getIdContrat());
        contrat.setDateSignature(dto.getDateSignature());
        contrat.setMontantTotal(dto.getMontantTotal());
        contrat.setValide(dto.isValide());
        return contratService.modifierContrat(contrat);
    }

    @DeleteMapping("/supprimer/{id}")
    public void supprimerContrat(@PathVariable Long id) {
        contratService.supprimerContrat(id);
    }

    @GetMapping("/liste")
    public List<Contrat> afficherListe() {
        return contratService.afficherListe();
    }

    @GetMapping("/{id}")
    public Contrat contratParId(@PathVariable Long id) {
        return contratService.contratParId(id);
    }
}