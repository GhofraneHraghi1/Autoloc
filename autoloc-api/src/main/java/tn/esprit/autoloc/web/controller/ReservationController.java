package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.service.IReservationService;
import tn.esprit.autoloc.web.dto.ReservationDTO;
import tn.esprit.autoloc.web.dto.ReservationMapper;

import java.util.List;


@Tag(name = "Reservations", description = "Gestion des réservations")
@RestController
@RequestMapping("/reservations")
@RequiredArgsConstructor
public class ReservationController {

    private final IReservationService reservationService;
    private final ReservationMapper reservationMapper;

    @Operation(summary = "Lister les réservations")
    @GetMapping
    public List<ReservationDTO> findAll() {
        return reservationMapper.toDtoList(reservationService.findAll());
    }

    @Operation(summary = "Consulter une réservation")
    @GetMapping("/{id}")
    public ReservationDTO findById(@PathVariable Long id) {
        return reservationMapper.toDto(reservationService.findById(id));
    }

    @Operation(summary = "Créer une réservation")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ReservationDTO create(@Valid @RequestBody ReservationDTO reservationDTO) {
        return reservationMapper.toDto(reservationService.create(reservationMapper.fromDto(reservationDTO)));
    }

    @Operation(summary = "Modifier une réservation")
    @PutMapping("/{id}")
    public ReservationDTO update(@PathVariable Long id,@Valid  @RequestBody ReservationDTO reservationDTO) {
        return reservationMapper.toDto(reservationService.update(id, reservationMapper.fromDto(reservationDTO)));
    }

    @Operation(summary = "Supprimer une réservation")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable Long id) {
        reservationService.deleteById(id);
    }
}