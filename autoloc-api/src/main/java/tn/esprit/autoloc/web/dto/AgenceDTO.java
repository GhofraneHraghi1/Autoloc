package tn.esprit.autoloc.web.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class AgenceDTO {


    @NotBlank
    private String nom;
    @NotBlank
    private String ville;
    @NotBlank
    private String adresse;
    @NotBlank
    private String telephone;


}
