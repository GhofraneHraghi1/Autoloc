package tn.esprit.autoloc.web.dto;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;
import tn.esprit.autoloc.domain.Paiement;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-11-29T12:03:45+0100",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.1 (Oracle Corporation)"
)
@Component
public class PaiementMapperImpl implements PaiementMapper {

    @Override
    public PaiementDTO toDto(Paiement paiement) {
        if ( paiement == null ) {
            return null;
        }

        PaiementDTO paiementDTO = new PaiementDTO();

        paiementDTO.setMontant( paiement.getMontant() );
        paiementDTO.setDatePaiement( paiement.getDatePaiement() );
        paiementDTO.setModePaiement( paiement.getModePaiement() );

        return paiementDTO;
    }

    @Override
    public Paiement fromDto(PaiementDTO paiementDTO) {
        if ( paiementDTO == null ) {
            return null;
        }

        Paiement paiement = new Paiement();

        paiement.setMontant( paiementDTO.getMontant() );
        paiement.setDatePaiement( paiementDTO.getDatePaiement() );
        paiement.setModePaiement( paiementDTO.getModePaiement() );

        return paiement;
    }

    @Override
    public List<PaiementDTO> toDtoList(List<Paiement> paiements) {
        if ( paiements == null ) {
            return null;
        }

        List<PaiementDTO> list = new ArrayList<PaiementDTO>( paiements.size() );
        for ( Paiement paiement : paiements ) {
            list.add( toDto( paiement ) );
        }

        return list;
    }

    @Override
    public List<Paiement> fromDtoList(List<PaiementDTO> paiementDTOs) {
        if ( paiementDTOs == null ) {
            return null;
        }

        List<Paiement> list = new ArrayList<Paiement>( paiementDTOs.size() );
        for ( PaiementDTO paiementDTO : paiementDTOs ) {
            list.add( fromDto( paiementDTO ) );
        }

        return list;
    }
}
