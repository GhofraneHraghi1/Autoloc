package tn.esprit.autoloc.web.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull; // AJOUTER CET IMPORT
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import tn.esprit.autoloc.domain.RoleEmployee;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeDTO {

    @NotBlank
    private String nom;

    @NotBlank
    private String prenom;

    @NotNull(message = "Le rôle est obligatoire") // REMPLACER @NotBlank PAR @NotNull
    private RoleEmployee role;
}