package tn.esprit.autoloc.web.dto;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;
import tn.esprit.autoloc.domain.Reservation;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-11-29T12:03:45+0100",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.1 (Oracle Corporation)"
)
@Component
public class ReservationMapperImpl implements ReservationMapper {

    @Override
    public ReservationDTO toDto(Reservation reservation) {
        if ( reservation == null ) {
            return null;
        }

        ReservationDTO reservationDTO = new ReservationDTO();

        reservationDTO.setDateDebut( reservation.getDateDebut() );
        reservationDTO.setDateFin( reservation.getDateFin() );
        reservationDTO.setStatut( reservation.getStatut() );

        return reservationDTO;
    }

    @Override
    public Reservation fromDto(ReservationDTO reservationDTO) {
        if ( reservationDTO == null ) {
            return null;
        }

        Reservation reservation = new Reservation();

        reservation.setDateDebut( reservationDTO.getDateDebut() );
        reservation.setDateFin( reservationDTO.getDateFin() );
        reservation.setStatut( reservationDTO.getStatut() );

        return reservation;
    }

    @Override
    public List<ReservationDTO> toDtoList(List<Reservation> reservations) {
        if ( reservations == null ) {
            return null;
        }

        List<ReservationDTO> list = new ArrayList<ReservationDTO>( reservations.size() );
        for ( Reservation reservation : reservations ) {
            list.add( toDto( reservation ) );
        }

        return list;
    }

    @Override
    public List<Reservation> fromDtoList(List<ReservationDTO> reservationDTOs) {
        if ( reservationDTOs == null ) {
            return null;
        }

        List<Reservation> list = new ArrayList<Reservation>( reservationDTOs.size() );
        for ( ReservationDTO reservationDTO : reservationDTOs ) {
            list.add( fromDto( reservationDTO ) );
        }

        return list;
    }
}
