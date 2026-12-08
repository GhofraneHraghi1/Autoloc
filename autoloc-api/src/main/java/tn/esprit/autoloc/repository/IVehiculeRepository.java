package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.autoloc.domain.Vehicule;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface IVehiculeRepository extends JpaRepository<Vehicule, Long> {

    // JPA Keywords : WHERE tarifJournalier >= ? ORDER BY tarifJournalier DESC
    List<Vehicule> findByTarifJournalierGreaterThanEqualOrderByTarifJournalierDesc(BigDecimal tarif);
    // JPQL : "v" est un alias pour l'entité Vehicule
    @Query("SELECT v FROM Vehicule v WHERE v.immatriculation = :immat")
    Optional<Vehicule> findByImmatriculationJpql(@Param("immat") String immatriculation);

    // JPQL avec jointure : on cherche les véhicules dont l'agence a un effectif >= :effectifMin
    @Query("SELECT v FROM Vehicule v JOIN v.agence a WHERE a.effectif >= :effectifMin")
    List<Vehicule> findByAgenceEffectifSuperieurOuEgal(@Param("effectifMin") Integer effectifMin);

    // JPQL : récupère les marques distinctes
    @Query("SELECT DISTINCT v.marque FROM Vehicule v")
    List<String> findAllMarques();

    // JPQL avec sous-requête : WHERE tarifJournalier > (SELECT AVG(v2.tarifJournalier) FROM Vehicule v2)
    @Query("SELECT v FROM Vehicule v WHERE v.tarifJournalier > (SELECT AVG(v2.tarifJournalier) FROM Vehicule v2) ORDER BY v.tarifJournalier DESC")
    List<Vehicule> findVehiculesTarifSuperieurMoyenne();
}