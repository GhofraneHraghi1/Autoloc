package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.calcul.VehiculeOffre;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.Employee;
import tn.esprit.autoloc.service.IAgenceService;
import tn.esprit.autoloc.web.dto.AgenceDTO;
import tn.esprit.autoloc.web.dto.AgenceMapper;
import tn.esprit.autoloc.web.dto.AgenceVehiculeCountDTO;

import java.util.List;

@Tag(name = "Agences", description = "Gestion des agences de location")
@RestController
@RequestMapping("/agences")
@RequiredArgsConstructor
public class AgenceController {

    private final IAgenceService agenceService;
    private final AgenceMapper agenceMapper; // Injection du Mapper

    @Operation(summary = "Lister les agences",
            description = "Retourne la liste complète des agences")
    @ApiResponse(responseCode = "200", description = "Liste retournée")
    @GetMapping
    public List<AgenceDTO> findAll() {
        // On récupère les entités, on les convertit en DTO
        return agenceMapper.toDtoList(agenceService.findAll());
    }

    @Operation(summary = "Consulter une agence")
    @ApiResponse(responseCode = "200", description = "Agence trouvée")
    @ApiResponse(responseCode = "404", description = "Agence introuvable")
    @GetMapping("/{id}")
    public AgenceDTO findById(
            @Parameter(description = "Identifiant de l'agence") @PathVariable Long id) {
        Agence agence = agenceService.findById(id);
        return agenceMapper.toDto(agence);
    }

    @Operation(summary = "Créer une agence",
            description = "L'identifiant doit être vide : il est généré par la base")
    @ApiResponse(responseCode = "201", description = "Agence créée")
    @ApiResponse(responseCode = "400", description = "Données invalides ou identifiant fourni")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AgenceDTO create(@Valid @RequestBody AgenceDTO agenceDTO) {
        // On convertit le DTO reçu en Entité
        Agence agence = agenceMapper.fromDto(agenceDTO);
        // On sauvegarde
        Agence savedAgence = agenceService.create(agence);
        // On renvoie le DTO
        return agenceMapper.toDto(savedAgence);
    }

    @Operation(summary = "Modifier une agence")
    @ApiResponse(responseCode = "200", description = "Agence modifiée")
    @ApiResponse(responseCode = "404", description = "Agence introuvable")
    @ApiResponse(responseCode = "400", description = "Données invalides")
    @PutMapping("/{id}")
    public AgenceDTO update(
            @Parameter(description = "Identifiant de l'agence") @PathVariable Long id,
            @Valid @RequestBody AgenceDTO agenceDTO) {
        // On convertit le DTO en Entité
        Agence agence = agenceMapper.fromDto(agenceDTO);
        // On met à jour via le service
        Agence updatedAgence = agenceService.update(id, agence);
        // On renvoie le DTO mis à jour
        return agenceMapper.toDto(updatedAgence);
    }

    @Operation(summary = "Supprimer une agence",
            description = "Les véhicules de l'agence sont conservés, sans agence")
    @ApiResponse(responseCode = "204", description = "Agence supprimée")
    @ApiResponse(responseCode = "404", description = "Agence introuvable")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(
            @Parameter(description = "Identifiant de l'agence") @PathVariable Long id) {
        agenceService.deleteById(id);
    }

    @Operation(summary = "Simuler le tarif des véhicules d'une agence")
    @GetMapping("/{id}/simuler")
    public String simuler(
            @PathVariable Long id,
            @RequestParam int nombreJours,
            @RequestParam VehiculeOffre offre) {
        // Cette méthode renvoie du texte, pas besoin de DTO
        return agenceService.simuler(id, nombreJours, offre);
    }

    @Operation(summary = "Ajouter une liste d'employés à une agence")
    @PostMapping("/{id}/employes")
    public AgenceDTO ajouterEmployes(
            @PathVariable Long id,
            @Valid @RequestBody List<Employee> employes) {
        Agence agence = agenceService.ajouterEmployes(id, employes);
        return agenceMapper.toDto(agence);
    }

    @Operation(summary = "Rechercher une agence par nom exact")
    @GetMapping("/search")
    public AgenceDTO findByNom(@RequestParam String nom) {
        Agence agence = agenceService.findByNom(nom);
        return agenceMapper.toDto(agence);
    }

    @Operation(summary = "Rechercher des agences par une partie de l'adresse")
    @GetMapping("/search/adresse")
    public List<AgenceDTO> findByAdresse(@RequestParam String motCle) {
        List<Agence> agences = agenceService.findByAdresseContaining(motCle);
        return agenceMapper.toDtoList(agences);
    }

    @Operation(summary = "Lister les agences avec leur nombre de véhicules")
    @GetMapping("/stats/vehicules")
    public List<AgenceVehiculeCountDTO> getAgencesWithVehiculeCount() {
        return agenceService.findAgencesWithVehiculeCount();
    }
}