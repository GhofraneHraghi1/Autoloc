package tn.esprit.autoloc.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.autoloc.domain.Paiement;
import tn.esprit.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.repository.IPaiementRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PaiementServiceImplTest {

    @Mock
    private IPaiementRepository paiementRepository;

    @InjectMocks
    private PaiementServiceImpl service;

    @Test
    void findById_existant_retourneLePaiement() {
        Paiement p = new Paiement();
        when(paiementRepository.findById(1L)).thenReturn(Optional.of(p));

        assertSame(p, service.findById(1L));
    }

    @Test
    void findById_inexistant_leveResourceNotFoundException() {
        when(paiementRepository.findById(9999L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> service.findById(9999L));
    }

    @Test
    void findAll_retourneTousLesPaiements() {
        when(paiementRepository.findAll()).thenReturn(List.of(new Paiement(), new Paiement()));

        assertEquals(2, service.findAll().size());
    }

    @Test
    void create_estInterdit_leveUnsupportedOperationException() {
        Paiement p = new Paiement();

        assertThrows(UnsupportedOperationException.class, () -> service.create(p));
        verifyNoInteractions(paiementRepository);
    }

    @Test
    void update_estInterdit_leveUnsupportedOperationException() {
        Paiement p = new Paiement();

        assertThrows(UnsupportedOperationException.class, () -> service.update(1L, p));
        verifyNoInteractions(paiementRepository);
    }

    @Test
    void deleteById_estInterdit_leveUnsupportedOperationException() {
        assertThrows(UnsupportedOperationException.class, () -> service.deleteById(1L));
        verifyNoInteractions(paiementRepository);
    }
}