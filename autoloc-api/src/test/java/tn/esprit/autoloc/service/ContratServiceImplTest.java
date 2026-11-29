package tn.esprit.autoloc.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.repository.IContratRepository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ContratServiceImplTest {

    @Mock
    private IContratRepository contratRepository;

    @InjectMocks
    private ContratServiceImpl service;

    private Contrat contratValide() {
        Contrat c = new Contrat();
        c.setDateSignature(LocalDate.of(2026, 11, 2));
        c.setMontantTotal(new BigDecimal("480"));
        c.setValide(true);
        return c;
    }

    @Test
    void create_contratValide_enregistreEtRetourneLeContrat() {
        Contrat c = contratValide();
        when(contratRepository.save(c)).thenReturn(c);

        assertSame(c, service.create(c));
        verify(contratRepository).save(c);
    }

    @Test
    void create_avecIdentifiant_leveIllegalArgumentException() {
        Contrat c = contratValide();
        c.setIdContrat(5L);

        assertThrows(IllegalArgumentException.class, () -> service.create(c));
        verify(contratRepository, never()).save(any());
    }

    @Test
    void create_montantTotalNul_leveIllegalArgumentException() {
        Contrat c = contratValide();
        c.setMontantTotal(null);

        assertThrows(IllegalArgumentException.class, () -> service.create(c));
        verify(contratRepository, never()).save(any());
    }

    @Test
    void findById_existant_retourneLeContrat() {
        Contrat c = contratValide();
        when(contratRepository.findById(1L)).thenReturn(Optional.of(c));

        assertSame(c, service.findById(1L));
    }

    @Test
    void findById_inexistant_leveResourceNotFoundException() {
        when(contratRepository.findById(9999L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> service.findById(9999L));
    }

    @Test
    void findAll_retourneTousLesContrats() {
        when(contratRepository.findAll()).thenReturn(List.of(contratValide(), contratValide()));

        assertEquals(2, service.findAll().size());
    }

    @Test
    void update_contratExistant_copieLesChamps() {
        Contrat existant = contratValide();
        Contrat nouveau = contratValide();
        nouveau.setMontantTotal(new BigDecimal("520"));
        when(contratRepository.findById(1L)).thenReturn(Optional.of(existant));
        when(contratRepository.save(existant)).thenReturn(existant);

        assertEquals(new BigDecimal("520"), service.update(1L, nouveau).getMontantTotal());
    }

    @Test
    void update_contratInexistant_leveResourceNotFoundException() {
        when(contratRepository.findById(9999L)).thenReturn(Optional.empty());

        // CORRECTION SONAR : On prépare le contrat en dehors de la lambda
        Contrat contrat = contratValide();

        assertThrows(ResourceNotFoundException.class,
                () -> service.update(9999L, contrat));
        verify(contratRepository, never()).save(any());
    }

    @Test
    void deleteById_existant_supprimeLeContrat() {
        when(contratRepository.existsById(1L)).thenReturn(true);

        service.deleteById(1L);

        verify(contratRepository).deleteById(1L);
    }

    @Test
    void deleteById_inexistant_leveResourceNotFoundException() {
        when(contratRepository.existsById(9999L)).thenReturn(false);

        assertThrows(ResourceNotFoundException.class, () -> service.deleteById(9999L));
        verify(contratRepository, never()).deleteById(any());
    }
}