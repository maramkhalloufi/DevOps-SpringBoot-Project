package tn.esprit.asi.autoloc.dto;

import lombok.Getter;
import lombok.Setter;
import tn.esprit.asi.autoloc.entities.RoleEmploye;

@Getter
@Setter
public class EmployeDTO {
    private Long idEmploye;
    private String nom;
    private String prenom;
    private RoleEmploye role;
}