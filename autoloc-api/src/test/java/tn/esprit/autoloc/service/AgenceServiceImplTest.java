package tn.esprit.autoloc.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.autoloc.calcul.VehiculeOffre;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.Employee;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.io.RapportAgence;
import tn.esprit.autoloc.io.RapportFactory;
import tn.esprit.autoloc.repository.IAgenceRepository;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AgenceServiceImplTest {

    @Mock
    private IAgenceRepository agenceRepository;
    @Mock
    private IVehiculeService vehiculeService;
    @Mock
    private RapportFactory rapportFactory;
    @Mock
    private IEmployeService employeService;

    @InjectMocks
    private AgenceServiceImpl service;

    private Agence agenceValide() {
        Agence agence = new Agence();
        agence.setNom("Agence Sousse");
        agence.setVille("Sousse");
        agence.setAdresse("10 Avenue Habib Bourguiba");
        agence.setTelephone("73123456");
        return agence;
    }

    // ---------- create ----------

    @Test
    void create_agenceValide_enregistreEtRetourneLAgence() {
        Agence agence = agenceValide();
        when(agenceRepository.save(agence)).thenReturn(agence);

        Agence resultat = service.create(agence);

        assertSame(agence, resultat);
        verify(agenceRepository).save(agence);
    }

    @Test
    void create_avecIdentifiant_leveIllegalArgumentException() {
        Agence agence = agenceValide();
        agence.setIdAgence(5L);

        assertThrows(IllegalArgumentException.class, () -> service.create(agence));
        verify(agenceRepository, never()).save(any());
    }

    @Test
    void create_nomVide_leveIllegalArgumentException() {
        Agence agence = agenceValide();
        agence.setNom("");

        assertThrows(IllegalArgumentException.class, () -> service.create(agence));
        verify(agenceRepository, never()).save(any());
    }

    // ---------- findById / findAll ----------

    @Test
    void findById_existant_retourneLAgence() {
        Agence agence = agenceValide();
        when(agenceRepository.findById(1L)).thenReturn(Optional.of(agence));

        assertSame(agence, service.findById(1L));
    }

    @Test
    void findById_inexistant_leveResourceNotFoundException() {
        when(agenceRepository.findById(9999L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> service.findById(9999L));
    }

    @Test
    void findAll_retourneToutesLesAgences() {
        when(agenceRepository.findAll()).thenReturn(List.of(agenceValide(), agenceValide()));

        assertEquals(2, service.findAll().size());
    }

    // ---------- update ----------

    @Test
    void update_agenceExistante_copieLesChamps() {
        Agence existante = agenceValide();
        Agence nouvelle = agenceValide();
        nouvelle.setNom("Agence Sousse Centre");
        when(agenceRepository.findById(1L)).thenReturn(Optional.of(existante));
        when(agenceRepository.save(existante)).thenReturn(existante);

        Agence resultat = service.update(1L, nouvelle);

        assertEquals("Agence Sousse Centre", resultat.getNom());
    }

    @Test
    void update_agenceInexistante_leveResourceNotFoundException() {
        when(agenceRepository.findById(9999L)).thenReturn(Optional.empty());

        // CORRECTION SONAR : On prépare l'agence en dehors de la lambda
        Agence agence = agenceValide();

        assertThrows(ResourceNotFoundException.class,
                () -> service.update(9999L, agence));
        verify(agenceRepository, never()).save(any());
    }

    // ---------- deleteById ----------

    @Test
    void deleteById_existant_supprimeLAgence() {
        when(agenceRepository.existsById(1L)).thenReturn(true);

        service.deleteById(1L);

        verify(agenceRepository).deleteById(1L);
    }

    @Test
    void deleteById_inexistant_leveResourceNotFoundException() {
        when(agenceRepository.existsById(9999L)).thenReturn(false);

        assertThrows(ResourceNotFoundException.class, () -> service.deleteById(9999L));
        verify(agenceRepository, never()).deleteById(any());
    }

    // ---------- hasVehicules ----------

    @Test
    void hasVehicules_agenceAvecVehicule_retourneTrue() {
        Agence agence = agenceValide();
        agence.setVehicules(new HashSet<>());
        agence.getVehicules().add(new Vehicule());
        when(agenceRepository.findById(1L)).thenReturn(Optional.of(agence));

        assertTrue(service.hasVehicules(1L));
    }

    @Test
    void hasVehicules_agenceSansVehicule_retourneFalse() {
        Agence agence = agenceValide();
        agence.setVehicules(new HashSet<>());
        when(agenceRepository.findById(1L)).thenReturn(Optional.of(agence));

        assertFalse(service.hasVehicules(1L));
    }

    // ---------- simuler ----------

    @Test
    void simuler_calculeLeTarifDeChaqueVehiculeEtRetourneLeRapport() {
        Agence agence = agenceValide();
        Vehicule vehicule = new Vehicule();
        vehicule.setIdVehicule(10L);
        agence.setVehicules(new HashSet<>());
        agence.getVehicules().add(vehicule);
        when(agenceRepository.findById(1L)).thenReturn(Optional.of(agence));
        when(vehiculeService.calculTarif(10L, 3, VehiculeOffre.STANDARD)).thenReturn(300.0);
        when(rapportFactory.creerRapport(anyString())).thenReturn(new RapportAgence("rapport"));

        String resultat = service.simuler(1L, 3, VehiculeOffre.STANDARD);

        assertEquals("rapport", resultat);
        verify(vehiculeService).calculTarif(10L, 3, VehiculeOffre.STANDARD);
    }

    // ---------- ajouterEmployes ----------

    @Test
    void ajouterEmployes_deuxEmployes_creeLesEmployesEtMetAJourLEffectif() {
        Agence agence = agenceValide();
        when(agenceRepository.findById(1L)).thenReturn(Optional.of(agence));
        when(agenceRepository.save(any())).thenAnswer(invocation -> invocation.getArgument(0));

        List<Employee> employes = new ArrayList<>();
        employes.add(new Employee());
        employes.add(new Employee());

        Agence resultat = service.ajouterEmployes(1L, employes);

        assertEquals(2, resultat.getEffectif());
        verify(employeService, times(2)).create(any(Employee.class));
    }
}