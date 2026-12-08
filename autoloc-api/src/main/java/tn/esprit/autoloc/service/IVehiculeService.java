package tn.esprit.autoloc.service;

import tn.esprit.autoloc.calcul.VehiculeOffre;
import tn.esprit.autoloc.domain.Vehicule;

import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeService extends IGenericService<Vehicule, Long> {

    double calculTarif(Long idVehicule, int nombreJours, VehiculeOffre offre);

    Vehicule desaffecte(Long id);

    Vehicule affecte(Long id, Long idAgence);

    Vehicule affecteEquipement(Long id, Long idEquipement);

    List<Vehicule> findByTarifSuperieurA(BigDecimal tarif);

    Vehicule findByImmatriculation(String immatriculation);

    List<Vehicule> findByAgenceEffectifSuperieurOuEgal(Integer effectifMin);

    List<String> findAllMarques();

    List<Vehicule> findVehiculesTarifSuperieurMoyenne();

    Vehicule ajouterVehiculeParDefaut();
}