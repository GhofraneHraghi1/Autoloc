package tn.esprit.autoloc.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.autoloc.domain.Employee;
import tn.esprit.autoloc.domain.RoleEmployee;
import tn.esprit.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.repository.IEmployeRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EmployeServiceImplTest {

    @Mock
    private IEmployeRepository employeRepository;

    @InjectMocks
    private EmployeServiceImpl service;

    private Employee employeValide() {
        Employee e = new Employee();
        e.setNom("Trabelsi");
        e.setPrenom("Sara");
        e.setRole(RoleEmployee.AGENT);
        return e;
    }

    @Test
    void create_employeValide_enregistreEtRetourneLEmploye() {
        Employee e = employeValide();
        when(employeRepository.save(e)).thenReturn(e);

        assertSame(e, service.create(e));
        verify(employeRepository).save(e);
    }

    @Test
    void create_avecIdentifiant_leveIllegalArgumentException() {
        Employee e = employeValide();
        e.setIdEmployee(5L);

        assertThrows(IllegalArgumentException.class, () -> service.create(e));
        verify(employeRepository, never()).save(any());
    }

    @Test
    void create_nomVide_leveIllegalArgumentException() {
        Employee e = employeValide();
        e.setNom("");

        assertThrows(IllegalArgumentException.class, () -> service.create(e));
        verify(employeRepository, never()).save(any());
    }

    @Test
    void findById_existant_retourneLEmploye() {
        Employee e = employeValide();
        when(employeRepository.findById(1L)).thenReturn(Optional.of(e));

        assertSame(e, service.findById(1L));
    }

    @Test
    void findById_inexistant_leveResourceNotFoundException() {
        when(employeRepository.findById(9999L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> service.findById(9999L));
    }

    @Test
    void findAll_retourneTousLesEmployes() {
        when(employeRepository.findAll()).thenReturn(List.of(employeValide(), employeValide()));

        assertEquals(2, service.findAll().size());
    }

    @Test
    void update_employeExistant_copieLesChamps() {
        Employee existant = employeValide();
        Employee nouveau = employeValide();
        nouveau.setRole(RoleEmployee.MANAGER);
        when(employeRepository.findById(1L)).thenReturn(Optional.of(existant));
        when(employeRepository.save(existant)).thenReturn(existant);

        assertEquals(RoleEmployee.MANAGER, service.update(1L, nouveau).getRole());
    }

    @Test
    void update_employeInexistant_leveResourceNotFoundException() {
        when(employeRepository.findById(9999L)).thenReturn(Optional.empty());

        // CORRECTION SONAR : On prépare l'employé en dehors de la lambda
        Employee employe = employeValide();

        assertThrows(ResourceNotFoundException.class,
                () -> service.update(9999L, employe));
        verify(employeRepository, never()).save(any());
    }

    @Test
    void deleteById_existant_supprimeLEmploye() {
        when(employeRepository.existsById(1L)).thenReturn(true);

        service.deleteById(1L);

        verify(employeRepository).deleteById(1L);
    }

    @Test
    void deleteById_inexistant_leveResourceNotFoundException() {
        when(employeRepository.existsById(9999L)).thenReturn(false);

        assertThrows(ResourceNotFoundException.class, () -> service.deleteById(9999L));
        verify(employeRepository, never()).deleteById(any());
    }
}