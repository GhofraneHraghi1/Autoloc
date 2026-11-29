package tn.esprit.autoloc.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.domain.StatutReservation;
import tn.esprit.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.repository.IReservationRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ReservationServiceImplTest {

    @Mock
    private IReservationRepository reservationRepository;

    @InjectMocks
    private ReservationServiceImpl service;

    private Reservation reservationValide() {
        Reservation r = new Reservation();
        r.setDateDebut(LocalDate.of(2026, 11, 10));
        r.setDateFin(LocalDate.of(2026, 11, 15));
        r.setStatut(StatutReservation.EN_ATTENTE);
        return r;
    }

    @Test
    void create_reservationValide_enregistreEtRetourneLaReservation() {
        Reservation r = reservationValide();
        when(reservationRepository.save(r)).thenReturn(r);

        assertSame(r, service.create(r));
        verify(reservationRepository).save(r);
    }

    @Test
    void create_avecIdentifiant_leveIllegalArgumentException() {
        Reservation r = reservationValide();
        r.setIdReservation(5L);

        assertThrows(IllegalArgumentException.class, () -> service.create(r));
        verify(reservationRepository, never()).save(any());
    }

    @Test
    void create_dateFinAvantDateDebut_leveIllegalArgumentException() {
        Reservation r = reservationValide();
        r.setDateFin(LocalDate.of(2026, 11, 1));

        assertThrows(IllegalArgumentException.class, () -> service.create(r));
        verify(reservationRepository, never()).save(any());
    }

    @Test
    void findById_existant_retourneLaReservation() {
        Reservation r = reservationValide();
        when(reservationRepository.findById(1L)).thenReturn(Optional.of(r));

        assertSame(r, service.findById(1L));
    }

    @Test
    void findById_inexistant_leveResourceNotFoundException() {
        when(reservationRepository.findById(9999L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> service.findById(9999L));
    }

    @Test
    void findAll_retourneToutesLesReservations() {
        when(reservationRepository.findAll())
                .thenReturn(List.of(reservationValide(), reservationValide()));

        assertEquals(2, service.findAll().size());
    }

    @Test
    void update_reservationExistante_copieLesChamps() {
        Reservation existante = reservationValide();
        Reservation nouvelle = reservationValide();
        nouvelle.setStatut(StatutReservation.CONFIRMEE);
        when(reservationRepository.findById(1L)).thenReturn(Optional.of(existante));
        when(reservationRepository.save(existante)).thenReturn(existante);

        assertEquals(StatutReservation.CONFIRMEE, service.update(1L, nouvelle).getStatut());
    }

    @Test
    void update_reservationInexistante_leveResourceNotFoundException() {
        when(reservationRepository.findById(9999L)).thenReturn(Optional.empty());

        // CORRECTION SONAR : On prépare la réservation en dehors de la lambda
        Reservation reservation = reservationValide();

        assertThrows(ResourceNotFoundException.class,
                () -> service.update(9999L, reservation));
        verify(reservationRepository, never()).save(any());
    }

    @Test
    void deleteById_existante_supprimeLaReservation() {
        when(reservationRepository.existsById(1L)).thenReturn(true);

        service.deleteById(1L);

        verify(reservationRepository).deleteById(1L);
    }

    @Test
    void deleteById_inexistante_leveResourceNotFoundException() {
        when(reservationRepository.existsById(9999L)).thenReturn(false);

        assertThrows(ResourceNotFoundException.class, () -> service.deleteById(9999L));
        verify(reservationRepository, never()).deleteById(any());
    }
}