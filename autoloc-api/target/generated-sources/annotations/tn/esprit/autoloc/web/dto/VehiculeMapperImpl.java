package tn.esprit.autoloc.web.dto;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;
import tn.esprit.autoloc.domain.Vehicule;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-11-29T12:03:45+0100",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.1 (Oracle Corporation)"
)
@Component
public class VehiculeMapperImpl implements VehiculeMapper {

    @Override
    public VehiculeDTO toDto(Vehicule vehicule) {
        if ( vehicule == null ) {
            return null;
        }

        VehiculeDTO vehiculeDTO = new VehiculeDTO();

        vehiculeDTO.setIdVehicule( vehicule.getIdVehicule() );
        vehiculeDTO.setImmatriculation( vehicule.getImmatriculation() );
        vehiculeDTO.setMarque( vehicule.getMarque() );
        vehiculeDTO.setModele( vehicule.getModele() );
        vehiculeDTO.setCategorie( vehicule.getCategorie() );
        vehiculeDTO.setTarifJournalier( vehicule.getTarifJournalier() );
        vehiculeDTO.setStatut( vehicule.getStatut() );

        return vehiculeDTO;
    }

    @Override
    public Vehicule fromDto(VehiculeDTO vehiculeDTO) {
        if ( vehiculeDTO == null ) {
            return null;
        }

        Vehicule vehicule = new Vehicule();

        vehicule.setIdVehicule( vehiculeDTO.getIdVehicule() );
        vehicule.setImmatriculation( vehiculeDTO.getImmatriculation() );
        vehicule.setMarque( vehiculeDTO.getMarque() );
        vehicule.setModele( vehiculeDTO.getModele() );
        vehicule.setCategorie( vehiculeDTO.getCategorie() );
        vehicule.setTarifJournalier( vehiculeDTO.getTarifJournalier() );
        vehicule.setStatut( vehiculeDTO.getStatut() );

        return vehicule;
    }

    @Override
    public List<VehiculeDTO> toDtoList(List<Vehicule> vehicules) {
        if ( vehicules == null ) {
            return null;
        }

        List<VehiculeDTO> list = new ArrayList<VehiculeDTO>( vehicules.size() );
        for ( Vehicule vehicule : vehicules ) {
            list.add( toDto( vehicule ) );
        }

        return list;
    }

    @Override
    public List<Vehicule> fromDtoList(List<VehiculeDTO> vehiculeDTOs) {
        if ( vehiculeDTOs == null ) {
            return null;
        }

        List<Vehicule> list = new ArrayList<Vehicule>( vehiculeDTOs.size() );
        for ( VehiculeDTO vehiculeDTO : vehiculeDTOs ) {
            list.add( fromDto( vehiculeDTO ) );
        }

        return list;
    }
}
