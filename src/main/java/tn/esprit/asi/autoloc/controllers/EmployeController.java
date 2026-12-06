package tn.esprit.asi.autoloc.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.asi.autoloc.dto.EmployeDTO;
import tn.esprit.asi.autoloc.entities.Employe;
import tn.esprit.asi.autoloc.services.IEmployeService;

import java.util.List;

@RestController
@RequestMapping("/employe")
@RequiredArgsConstructor
public class EmployeController {

    private final IEmployeService employeService;

    @PostMapping("/ajouter")
    public Employe ajouterEmploye(@RequestBody EmployeDTO dto) {
        Employe employe = new Employe();
        employe.setNom(dto.getNom());
        employe.setPrenom(dto.getPrenom());
        employe.setRole(dto.getRole());
        return employeService.ajouterEmploye(employe);
    }

    @PutMapping("/modifier")
    public Employe modifierEmploye(@RequestBody EmployeDTO dto) {
        Employe employe = employeService.getEmployeById(dto.getIdEmploye());
        employe.setNom(dto.getNom());
        employe.setPrenom(dto.getPrenom());
        employe.setRole(dto.getRole());
        return employeService.modifierEmploye(employe);
    }

    @DeleteMapping("/supprimer/{id}")
    public void supprimerEmploye(@PathVariable Long id) {
        employeService.supprimerEmploye(id);
    }

    @GetMapping("/liste")
    public List<Employe> afficherListe() {
        return employeService.afficherListe();
    }

    @GetMapping("/{id}")
    public Employe employeParId(@PathVariable Long id) {
        return employeService.employeParId(id);
    }
}