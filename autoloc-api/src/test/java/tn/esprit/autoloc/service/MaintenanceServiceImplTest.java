package tn.esprit.autoloc.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.autoloc.domain.Maintenance;
import tn.esprit.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.repository.IMaintenanceRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class MaintenanceServiceImplTest {

    @Mock
    private IMaintenanceRepository maintenanceRepository;

    @InjectMocks
    private MaintenanceServiceImpl service;

    private Maintenance maintenanceValide() {
        Maintenance m = new Maintenance();
        m.setDateDebut(LocalDate.of(2026, 11, 1));
        m.setDateFin(LocalDate.of(2026, 11, 3));
        m.setDescription("Vidange");
        return m;
    }

    @Test
    void create_maintenanceValide_enregistreEtRetourneLaMaintenance() {
        Maintenance m = maintenanceValide();
        when(maintenanceRepository.save(m)).thenReturn(m);

        assertSame(m, service.create(m));
        verify(maintenanceRepository).save(m);
    }

    @Test
    void create_avecIdentifiant_leveIllegalArgumentException() {
        Maintenance m = maintenanceValide();
        m.setIdMaintenance(5L);

        assertThrows(IllegalArgumentException.class, () -> service.create(m));
        verify(maintenanceRepository, never()).save(any());
    }

    @Test
    void create_descriptionVide_leveIllegalArgumentException() {
        Maintenance m = maintenanceValide();
        m.setDescription("");

        assertThrows(IllegalArgumentException.class, () -> service.create(m));
        verify(maintenanceRepository, never()).save(any());
    }

    @Test
    void findById_existante_retourneLaMaintenance() {
        Maintenance m = maintenanceValide();
        when(maintenanceRepository.findById(1L)).thenReturn(Optional.of(m));

        assertSame(m, service.findById(1L));
    }

    @Test
    void findById_inexistante_leveResourceNotFoundException() {
        when(maintenanceRepository.findById(9999L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> service.findById(9999L));
    }

    @Test
    void findAll_retourneToutesLesMaintenances() {
        when(maintenanceRepository.findAll())
                .thenReturn(List.of(maintenanceValide(), maintenanceValide()));

        assertEquals(2, service.findAll().size());
    }

    @Test
    void update_maintenanceExistante_copieLesChamps() {
        Maintenance existante = maintenanceValide();
        Maintenance nouvelle = maintenanceValide();
        nouvelle.setDescription("Révision complète");
        when(maintenanceRepository.findById(1L)).thenReturn(Optional.of(existante));
        when(maintenanceRepository.save(existante)).thenReturn(existante);

        assertEquals("Révision complète", service.update(1L, nouvelle).getDescription());
    }

    @Test
    void update_maintenanceInexistante_leveResourceNotFoundException() {
        when(maintenanceRepository.findById(9999L)).thenReturn(Optional.empty());

        // CORRECTION SONAR : On prépare la maintenance en dehors de la lambda
        Maintenance maintenance = maintenanceValide();

        assertThrows(ResourceNotFoundException.class,
                () -> service.update(9999L, maintenance));
        verify(maintenanceRepository, never()).save(any());
    }

    @Test
    void deleteById_existante_supprimeLaMaintenance() {
        when(maintenanceRepository.existsById(1L)).thenReturn(true);

        service.deleteById(1L);

        verify(maintenanceRepository).deleteById(1L);
    }

    @Test
    void deleteById_inexistante_leveResourceNotFoundException() {
        when(maintenanceRepository.existsById(9999L)).thenReturn(false);

        assertThrows(ResourceNotFoundException.class, () -> service.deleteById(9999L));
        verify(maintenanceRepository, never()).deleteById(any());
    }
}