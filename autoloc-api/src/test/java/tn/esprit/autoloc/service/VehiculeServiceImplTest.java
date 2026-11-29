package tn.esprit.autoloc.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.autoloc.calcul.IStrategieTarif;
import tn.esprit.autoloc.calcul.TarifStandard;
import tn.esprit.autoloc.calcul.VehiculeOffre;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.repository.IAgenceRepository;
import tn.esprit.autoloc.repository.IVehiculeRepository;

import java.math.BigDecimal;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class VehiculeServiceImplTest {

    @Mock
    private IVehiculeRepository vehiculeRepository;
    @Mock
    private IAgenceRepository agenceRepository;
    @Mock
    private IEquipementService equipementService;

    private VehiculeServiceImpl service;

    @BeforeEach
    void setUp() {
        IStrategieTarif standard = new TarifStandard();
        Map<String, IStrategieTarif> strategies =
                Map.of("standard", standard, "STANDARD", standard);
        service = new VehiculeServiceImpl(vehiculeRepository, strategies,
                agenceRepository, equipementService);
    }

    private Vehicule vehiculeValide() {
        Vehicule v = new Vehicule();
        v.setImmatriculation("123TUN2026");
        v.setMarque("Kia");
        v.setModele("Picanto");
        v.setCategorie(CategorieVehicule.CITADINE);
        v.setTarifJournalier(new BigDecimal("100"));
        v.setStatut(StatutVehicule.DISPONIBLE);
        return v;
    }

    // ---------- create ----------

    @Test
    void create_vehiculeValide_enregistreEtRetourneLeVehicule() {
        Vehicule v = vehiculeValide();
        when(vehiculeRepository.save(v)).thenReturn(v);

        assertSame(v, service.create(v));
        verify(vehiculeRepository).save(v);
    }

    @Test
    void create_avecIdentifiant_leveIllegalArgumentException() {
        Vehicule v = vehiculeValide();
        v.setIdVehicule(5L);

        assertThrows(IllegalArgumentException.class, () -> service.create(v));
        verify(vehiculeRepository, never()).save(any());
    }

    @Test
    void create_immatriculationVide_leveIllegalArgumentException() {
        Vehicule v = vehiculeValide();
        v.setImmatriculation("");

        assertThrows(IllegalArgumentException.class, () -> service.create(v));
        verify(vehiculeRepository, never()).save(any());
    }

    // ---------- findById / update / delete ----------

    @Test
    void findById_existant_retourneLeVehicule() {
        Vehicule v = vehiculeValide();
        when(vehiculeRepository.findById(1L)).thenReturn(Optional.of(v));

        assertSame(v, service.findById(1L));
    }

    @Test
    void findById_inexistant_leveResourceNotFoundException() {
        when(vehiculeRepository.findById(9999L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> service.findById(9999L));
    }

    @Test
    void update_vehiculeExistant_copieLesChamps() {
        Vehicule existant = vehiculeValide();
        Vehicule nouveau = vehiculeValide();
        nouveau.setMarque("Hyundai");
        when(vehiculeRepository.findById(1L)).thenReturn(Optional.of(existant));
        when(vehiculeRepository.save(existant)).thenReturn(existant);

        assertEquals("Hyundai", service.update(1L, nouveau).getMarque());
    }

    @Test
    void deleteById_existant_supprimeLeVehicule() {
        when(vehiculeRepository.existsById(1L)).thenReturn(true);

        service.deleteById(1L);

        verify(vehiculeRepository).deleteById(1L);
    }

    @Test
    void deleteById_inexistant_leveResourceNotFoundException() {
        when(vehiculeRepository.existsById(9999L)).thenReturn(false);

        assertThrows(ResourceNotFoundException.class, () -> service.deleteById(9999L));
        verify(vehiculeRepository, never()).deleteById(any());
    }

    // ---------- calculTarif ----------

    @Test
    void calculTarif_offreStandard_multiplieLeTarifParLeNombreDeJours() {
        when(vehiculeRepository.findById(1L)).thenReturn(Optional.of(vehiculeValide()));

        double tarif = service.calculTarif(1L, 3, VehiculeOffre.STANDARD);

        assertEquals(300.0, tarif, 0.001);
    }

    // ---------- affectations ----------

    @Test
    void desaffecte_vehiculeAvecAgence_retireLAgence() {
        Vehicule v = vehiculeValide();
        v.setAgence(new Agence());
        when(vehiculeRepository.findById(1L)).thenReturn(Optional.of(v));
        when(vehiculeRepository.save(v)).thenReturn(v);

        assertNull(service.desaffecte(1L).getAgence());
    }

    @Test
    void affecte_agenceExistante_rattacheLeVehiculeALAgence() {
        Vehicule v = vehiculeValide();
        Agence agence = new Agence();
        when(vehiculeRepository.findById(1L)).thenReturn(Optional.of(v));
        when(agenceRepository.findById(2L)).thenReturn(Optional.of(agence));
        when(vehiculeRepository.save(v)).thenReturn(v);

        assertSame(agence, service.affecte(1L, 2L).getAgence());
    }

    @Test
    void affecte_agenceInexistante_leveResourceNotFoundException() {
        when(vehiculeRepository.findById(1L)).thenReturn(Optional.of(vehiculeValide()));
        when(agenceRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> service.affecte(1L, 99L));
        verify(vehiculeRepository, never()).save(any());
    }

    @Test
    void affecteEquipement_ajouteLeVehiculeALEquipement() {
        Vehicule v = vehiculeValide();
        Equipement equipement = new Equipement();
        when(vehiculeRepository.findById(1L)).thenReturn(Optional.of(v));
        when(equipementService.findById(5L)).thenReturn(equipement);

        Vehicule resultat = service.affecteEquipement(1L, 5L);

        assertSame(v, resultat);
        assertTrue(equipement.getVehicules().contains(v));
    }
}