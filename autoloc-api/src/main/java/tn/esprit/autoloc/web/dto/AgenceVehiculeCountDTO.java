package tn.esprit.autoloc.web.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AgenceVehiculeCountDTO {
    private String nomAgence;
    private Long nombreVehicules;

    // NOUVEAUX CHAMPS (Étape 8)
    private Integer effectif;     // La valeur enregistrée dans l'entité Agence
    private Long nbEmployes;      // Le nombre réel d'employés (calculé par COUNT)
}