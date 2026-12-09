package tn.esprit.autoloc.service;

import tn.esprit.autoloc.calcul.VehiculeOffre;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.Employee;
import tn.esprit.autoloc.web.dto.AgenceVehiculeCountDTO;

import java.util.List;

public interface IAgenceService extends IGenericService<Agence, Long> {
    String simuler(Long idAgence, int nombreJours, VehiculeOffre offre);
    Agence ajouterEmployes(Long idAgence, List<Employee> employes);

    // LA MÉTHODE AJOUTÉE ICI
    Agence findByNom(String nom);
    List<Agence> findByAdresseContaining(String motCle);

    List<AgenceVehiculeCountDTO> findAgencesWithVehiculeCount();

    void checkEffectif();
}