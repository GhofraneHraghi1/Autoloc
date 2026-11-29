package tn.esprit.autoloc.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.repository.IClientRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ClientServiceImplTest {

    @Mock
    private IClientRepository clientRepository;

    @InjectMocks
    private ClientServiceImpl service;

    private Client clientValide() {
        Client c = new Client();
        c.setNom("Ben Salah");
        c.setPrenom("Amine");
        c.setEmail("amine@example.com");
        c.setTelephone("22123456");
        c.setNumPermis("P123456");
        return c;
    }

    @Test
    void create_clientValide_enregistreEtRetourneLeClient() {
        Client c = clientValide();
        when(clientRepository.save(c)).thenReturn(c);

        assertSame(c, service.create(c));
        verify(clientRepository).save(c);
    }

    @Test
    void create_avecIdentifiant_leveIllegalArgumentException() {
        Client c = clientValide();
        c.setIdClient(5L);

        assertThrows(IllegalArgumentException.class, () -> service.create(c));
        verify(clientRepository, never()).save(any());
    }

    @Test
    void create_emailVide_leveIllegalArgumentException() {
        Client c = clientValide();
        c.setEmail("");

        assertThrows(IllegalArgumentException.class, () -> service.create(c));
        verify(clientRepository, never()).save(any());
    }

    @Test
    void findById_existant_retourneLeClient() {
        Client c = clientValide();
        when(clientRepository.findById(1L)).thenReturn(Optional.of(c));

        assertSame(c, service.findById(1L));
    }

    @Test
    void findById_inexistant_leveResourceNotFoundException() {
        when(clientRepository.findById(9999L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> service.findById(9999L));
    }

    @Test
    void findAll_retourneTousLesClients() {
        when(clientRepository.findAll()).thenReturn(List.of(clientValide(), clientValide()));

        assertEquals(2, service.findAll().size());
    }

    @Test
    void update_clientExistant_copieLesChamps() {
        Client existant = clientValide();
        Client nouveau = clientValide();
        nouveau.setPrenom("Amine Modifié");
        when(clientRepository.findById(1L)).thenReturn(Optional.of(existant));
        when(clientRepository.save(existant)).thenReturn(existant);

        assertEquals("Amine Modifié", service.update(1L, nouveau).getPrenom());
    }

    @Test
    void update_clientInexistant_leveResourceNotFoundException() {
        when(clientRepository.findById(9999L)).thenReturn(Optional.empty());

        // CORRECTION SONAR : On prépare le client en dehors de la lambda
        Client client = clientValide();

        assertThrows(ResourceNotFoundException.class,
                () -> service.update(9999L, client));
        verify(clientRepository, never()).save(any());
    }

    @Test
    void deleteById_existant_supprimeLeClient() {
        when(clientRepository.existsById(1L)).thenReturn(true);

        service.deleteById(1L);

        verify(clientRepository).deleteById(1L);
    }

    @Test
    void deleteById_inexistant_leveResourceNotFoundException() {
        when(clientRepository.existsById(9999L)).thenReturn(false);

        assertThrows(ResourceNotFoundException.class, () -> service.deleteById(9999L));
        verify(clientRepository, never()).deleteById(any());
    }
}