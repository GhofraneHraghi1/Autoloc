package tn.esprit.autoloc.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.repository.IEquipementRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EquipementServiceImplTest {

    @Mock
    private IEquipementRepository equipementRepository;

    @InjectMocks
    private EquipementServiceImpl service;

    private Equipement equipementValide() {
        Equipement e = new Equipement();
        e.setLibelle("GPS");
        return e;
    }

    @Test
    void create_equipementValide_enregistreEtRetourneLEquipement() {
        Equipement e = equipementValide();
        when(equipementRepository.save(e)).thenReturn(e);

        assertSame(e, service.create(e));
        verify(equipementRepository).save(e);
    }

    @Test
    void create_avecIdentifiant_leveIllegalArgumentException() {
        Equipement e = equipementValide();
        e.setIdEquipement(5L);

        assertThrows(IllegalArgumentException.class, () -> service.create(e));
        verify(equipementRepository, never()).save(any());
    }

    @Test
    void create_libelleVide_leveIllegalArgumentException() {
        Equipement e = equipementValide();
        e.setLibelle("");

        assertThrows(IllegalArgumentException.class, () -> service.create(e));
        verify(equipementRepository, never()).save(any());
    }

    @Test
    void findById_existant_retourneLEquipement() {
        Equipement e = equipementValide();
        when(equipementRepository.findById(1L)).thenReturn(Optional.of(e));

        assertSame(e, service.findById(1L));
    }

    @Test
    void findById_inexistant_leveResourceNotFoundException() {
        when(equipementRepository.findById(9999L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> service.findById(9999L));
    }

    @Test
    void findAll_retourneTousLesEquipements() {
        when(equipementRepository.findAll())
                .thenReturn(List.of(equipementValide(), equipementValide()));

        assertEquals(2, service.findAll().size());
    }

    @Test
    void update_equipementExistant_copieLeLibelle() {
        Equipement existant = equipementValide();
        Equipement nouveau = equipementValide();
        nouveau.setLibelle("Siège bébé");
        when(equipementRepository.findById(1L)).thenReturn(Optional.of(existant));
        when(equipementRepository.save(existant)).thenReturn(existant);

        assertEquals("Siège bébé", service.update(1L, nouveau).getLibelle());
    }

    @Test
    void update_equipementInexistant_leveResourceNotFoundException() {
        when(equipementRepository.findById(9999L)).thenReturn(Optional.empty());

        // CORRECTION SONAR : On prépare l'équipement en dehors de la lambda
        Equipement equipement = equipementValide();

        assertThrows(ResourceNotFoundException.class,
                () -> service.update(9999L, equipement));
        verify(equipementRepository, never()).save(any());
    }

    @Test
    void deleteById_existant_supprimeLEquipement() {
        when(equipementRepository.existsById(1L)).thenReturn(true);

        service.deleteById(1L);

        verify(equipementRepository).deleteById(1L);
    }

    @Test
    void deleteById_inexistant_leveResourceNotFoundException() {
        when(equipementRepository.existsById(9999L)).thenReturn(false);

        assertThrows(ResourceNotFoundException.class, () -> service.deleteById(9999L));
        verify(equipementRepository, never()).deleteById(any());
    }
}